# Project Management & Risk Register (Iteration 0)

GitHub Project Board: [Rotten Potatoes - Assignment 1](https://github.com/users/Kiadtisak05/projects/2/views/1) (Public — เปิดดูได้ทุกคน)
Customer Proxy: Nightlynight24 (จีน)
ยืนยัน Backlog ล่าสุด: 22 ธันวาคม 2569 ([docs/customer-evidence.md](customer-evidence.md))


## Acceptance Record (Iteration 0 — Domain Level)
Story ที่ Merge เข้า main และผ่านทั้ง Happy Path & Sad Path ใน CI แล้ว (อยู่ในคอลัมน์ Delivered บน Board รอ Customer Proxy ตรวจรับเป็น Accepted):

  - US01 (2 pts) — movie_filter.feature (CI เขียว)
  - US03 (2 pts) — movie_sort.feature (CI เขียว)
  - US04 (2 pts) — movie_details.feature (CI เขียว, PR #9)

## Risk Register
| # | ความเสี่ยง | โอกาส | ผลกระทบ | แผนลดความเสี่ยง / แผนรับมือ | ผู้ดูแล |
|---|---|---|---|---|---|
| 1 | Board ตั้งเป็น Private ทำให้ผู้ตรวจ/อาจารย์เข้าดูไม่ได้ | ต่ำ (ปิดความเสี่ยงแล้ว) | สูง | ตั้ง Board เป็น Public แล้วที่ [projects/2/views/1](https://github.com/users/Kiadtisak05/projects/2/views/1) และทดสอบเปิดดูได้จริง | Account A (Nightlynight24) |
| 2 | งาน merge แล้วแต่ยังไม่ผ่าน Customer Proxy (เข้าใจผิดว่า Accepted) | กลาง | สูง | แยกสถานะ Delivered กับ Accepted ชัดเจน และนับ Velocity เฉพาะใบที่ Customer Proxy ยอมรับเป็น Accepted | Account A (Nightlynight24) |
| 3 | แก้โค้ดแล้วติด Checkstyle หรือ CI แดงบน main | ต่ำ | สูง | บังคับรัน ./mvnw -B verify ให้เขียวและ 0 Checkstyle violations ทุกครั้งก่อนเปิด PR | Account B (Kiadtisak05) |
| 4 | สมาชิกแก้ไฟล์ชนกัน (Merge Conflict) | กลาง | กลาง | แตก branch ย่อยต่อ 1 งาน และ git pull จาก main ก่อนเริ่มงานทุกครั้ง | ทั้งคู่ |