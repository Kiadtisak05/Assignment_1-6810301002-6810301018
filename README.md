# Rotten Potatoes — Assignment #1 (Iteration 0)

[![CI](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/actions/workflows/ci.yml)

วิชา 310-2205 Software Engineering • สมาชิกคู่: [Nightlynight24](https://github.com/Nightlynight24) (จีน — 6810301002, Account A / Customer Proxy) และ [Kiadtisak05](https://github.com/Kiadtisak05) (นิว — 6810301018, Account B)

## 1. Product Vision และหลักฐานจากลูกค้า
Rotten Potatoes ช่วยให้ผู้ชมและผู้ปกครองค้นหา กรองภาพยนตร์ตามเรต MPAA เรียงตามปีฉาย และดูรายละเอียดภาพยนตร์ได้รวดเร็วในหน้าเดียว โดยไม่ต้องเปิดดูทีละเรื่อง

- **สถานะหลักฐานลูกค้า:** Confirmed (22 ธันวาคม 2569) โดย `Nightlynight24` ในบทบาท Customer Proxy
- **เอกสารหลักฐานและขอบเขต:** [docs/customer-evidence.md](docs/customer-evidence.md)

## 2. User Stories (6 ข้อ — ผ่าน SMART), Lo-Fi Storyboards และ Velocity
แต่ละ Issue มีโครงสร้าง `As a / So that / I want`, Acceptance Criteria (Happy Path & Sad Path), Story Points (ทุกใบ ≤ 3 points), Rank, Priority และ Timebox ชัดเจน

| Story (GitHub Issue) | Points | Rank | Priority | Timebox | สถานะบน Board | Lo-Fi Storyboard |
|---|---:|---:|---|---|---|---|
| [US01 – Filter movies by rating](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/issues/3) | 2 | 1 | High | Iteration 1 | Delivered | [ภาพ US01](docs/lofi/us01-filter-by-rating.jpg) |
| [US02 – Add new movie entry](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/issues/4) | 3 | 2 | High | Iteration 1 | Backlog | [ภาพ US02](docs/lofi/us02-add-new-movie.jpg) |
| [US03 – Sort movies newest first](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/issues/5) | 2 | 3 | High | Iteration 1 | Delivered | — |
| [US04 – View movie details](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/issues/6) | 2 | 4 | Medium | Iteration 2 | Delivered | [ภาพ US04](docs/lofi/us04-view-movie-details.jpg) |
| [US05 – Search movies by part of a title](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/issues/7) | 3 | 5 | Medium | Iteration 2 | Backlog | — |
| [US06 – Clear the rating filter](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/issues/8) | 1 | 6 | Low | Iteration 3 | Backlog | — |

- **ผลรวม Story Points:** ทั้งหมด 6 ข้อ = **13 points** (5 อันดับแรก `US01 → US02 → US03 → US04 → US05` = **10 points**)
- **Story Cards:** [docs/lofi/story-cards.jpg](docs/lofi/story-cards.jpg) (รวมเข้า `main` ผ่าน [PR #2](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/pull/2))
- **Confirmed Velocity (Iteration 0):** **0 points** *(นับเฉพาะ Story ที่ Customer Proxy ตรวจรับและย้ายเข้าคอลัมน์ `Accepted` บน Board แล้วเท่านั้น ปัจจุบัน `US01`, `US03`, `US04` รวม 6 points อยู่ในคอลัมน์ `Delivered` รอ Customer Proxy ตรวจรับ)*

## 3. หลักฐานการทดสอบ BDD และ CI (3 ไฟล์ `.feature` บน Domain Class)
รันทดสอบอัตโนมัติด้วย Cucumber + JUnit 6 + AssertJ + JaCoCo + Checkstyle ใน [GitHub Actions](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/actions) (`./mvnw -B verify` ผ่านครบ 49 tests, 6 Cucumber Scenarios, Coverage ผ่าน และ 0 Checkstyle violations):

| Story | ไฟล์ Feature | พฤติกรรมที่ทดสอบ (Happy & Sad Path) |
|---|---|---|
| US01 | [movie_filter.feature](src/test/resources/features/movie_filter.feature) | กรองหนังตามเรต (PG-13) และกรณีไม่มีหนังเรตที่เลือก (G) |
| US03 | [movie_sort.feature](src/test/resources/features/movie_sort.feature) | เรียงหนังใหม่สุดก่อน และกรณีคลังหนังว่าง |
| US04 | [movie_details.feature](src/test/resources/features/movie_details.feature) | ค้นหา "Inception" ตรวจชื่อ/เรต/ปีฉาย และค้นหา "Avatar" แล้วไม่พบ ([PR #9](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/pull/9)) |

## 4. Project Board และตารางความเสี่ยง (Risk Register)
- **GitHub Project Board (Public):** [Rotten Potatoes - Assignment 1](https://github.com/users/Kiadtisak05/projects/2/views/1) — แสดง 6 คอลัมน์ตาม State Machine (`Icebox → Backlog → Started → Finished → Delivered → Accepted`)
- **แผนงานและตารางความเสี่ยง (Risk Register):** [docs/PM-A1.md](docs/PM-A1.md) (รวมเข้า `main` ผ่าน [PR #10](https://github.com/Kiadtisak05/Assignment_1-6810301002-6810301018/pull/10))

## 5. วิธีรันตรวจสอบในเครื่อง (JDK 25)
```powershell
# Windows PowerShell
.\mvnw.cmd -B verify

# macOS / Linux
./mvnw -B verify
```

## 6. การเปิดเผยการใช้ AI (AI Disclosure — กติกาขั้น R1)
ทีมเปิดเผยการใช้ผู้ช่วย AI ในการร่างเอกสาร, ไฟล์ `movie_details.feature`, `MovieSteps.java` และ `README.md` โดยทีมอ่านตรวจสอบทุกบรรทัด รัน `./mvnw -B verify` ผ่านสีเขียวและ 0 Checkstyle violations และรีวิวผ่าน Pull Request ทุกครั้ง ดูรายละเอียดใน [docs/AI_LOG.md](docs/AI_LOG.md)

## 7. เอกสารอ้างอิง (References)
1. Fox, A., & Patterson, D. (2021). *Engineering Software as a Service: An Agile Approach Using Cloud Computing* (2nd ed.). Pogo Press. — ใช้อ้างอิงหลักการเขียน User Stories แบบ SMART, การแตก Story, State Machine ของ Board และ Velocity
2. Cucumber. [Gherkin Reference](https://cucumber.io/docs/gherkin/reference/) — ใช้อ้างอิงโครงสร้าง `Feature`, `Scenario` และ `Given / When / Then` สำหรับชุดทดสอบ BDD
3. GitHub Docs. [About continuous integration](https://docs.github.com/en/actions/get-started/continuous-integration) — ใช้อ้างอิงการตั้งค่า GitHub Actions CI Workflow และ Status Badge บน `README.md`
