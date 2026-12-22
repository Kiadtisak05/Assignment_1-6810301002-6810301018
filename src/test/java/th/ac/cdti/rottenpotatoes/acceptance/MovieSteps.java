package th.ac.cdti.rottenpotatoes.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.MovieCatalog;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/**
 * Step definitions for movie_filter, movie_sort, and movie_details features,
 * run directly against the plain-Java domain.
 */
public class MovieSteps {

  private final List<Movie> movies = new ArrayList<>();
  private List<String> shown;
  private Optional<Movie> selectedMovie;

  @Given("a movie {string} rated {string} released in {int} is in the catalog")
  public void addMovieToTheCatalog(String title, String label, int year) {
    movies.add(new Movie(title, Rating.fromLabel(label), "", LocalDate.of(year, 1, 1)));
  }

  @Given("the catalog is empty")
  public void theCatalogIsEmpty() {
    movies.clear();
  }

  /** Keeps only the titles, because the Then steps compare titles. */
  @When("I filter movies by rating {string}")
  public void filterMoviesByRating(String label) {
    shown = new MovieCatalog(movies).byRating(Rating.fromLabel(label)).stream()
        .map(Movie::title)
        .toList();
  }

  /** Asks for every movie, so the limit never hides one. */
  @When("I sort movies newest first")
  public void sortMoviesNewestFirst() {
    shown = new MovieCatalog(movies).newestFirst(movies.size()).stream()
        .map(Movie::title)
        .toList();
  }

  /** Looks up a single movie by title for the details view. */
  @When("I view details for the movie {string}")
  public void viewDetailsForMovie(String title) {
    selectedMovie = new MovieCatalog(movies).findByTitle(title);
  }

  @Then("I should see {string}")
  public void shouldSee(String title) {
    assertThat(shown).contains(title);
  }

  @Then("I should not see {string}")
  public void shouldNotSee(String title) {
    assertThat(shown).doesNotContain(title);
  }

  @Then("I should see the titles {string} in that order")
  public void shouldSeeTheTitlesInThatOrder(String titles) {
    assertThat(shown).containsExactly(titles.split(", "));
  }

  @Then("I should see no movies")
  public void shouldSeeNoMovies() {
    assertThat(shown).isEmpty();
  }

  /** Verifies title, rating label, and release year of the selected movie. */
  @Then("I should see movie details with title {string}, rating {string}, and release year {int}")
  public void shouldSeeMovieDetails(String title, String label, int year) {
    assertThat(selectedMovie).isPresent();
    Movie movie = selectedMovie.orElseThrow();
    assertThat(movie.title()).isEqualTo(title);
    assertThat(movie.rating().label()).isEqualTo(label);
    assertThat(movie.releaseDate().getYear()).isEqualTo(year);
  }

  @Then("I should see that the movie was not found")
  public void shouldSeeMovieNotFound() {
    assertThat(selectedMovie).isEmpty();
  }
}
