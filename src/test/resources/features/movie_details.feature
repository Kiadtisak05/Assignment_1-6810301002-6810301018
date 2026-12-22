Feature: View movie details
  As a moviegoer
  So that I can decide whether to watch a movie
  I want to view its rating and release year by title

  Scenario: Happy path - view details of an existing movie
    Given a movie "Inception" rated "PG-13" released in 2010 is in the catalog
    And a movie "Alien" rated "R" released in 1979 is in the catalog
    When I view details for the movie "Inception"
    Then I should see movie details with title "Inception", rating "PG-13", and release year 2010

  Scenario: Sad path - movie is not found in the catalog
    Given a movie "Inception" rated "PG-13" released in 2010 is in the catalog
    When I view details for the movie "Avatar"
    Then I should see that the movie was not found
