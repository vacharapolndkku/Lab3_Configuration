# Lab3_Configuration

Lab 3 กิจกรรมที่ 3.3 วิชา CP353004 Software Engineering เทอม 2/2569

ทำโปรแกรม FizzBuzz ด้วย Java แบบ TDD ใช้ JUnit 5 เขียนเทส แล้วแบ่งงานกันทำผ่าน GitHub

## โจทย์
แสดงเลข 1-100
- เลขที่หาร 3 ลงตัว แสดง Fizz
- เลขที่หาร 5 ลงตัว แสดง Buzz
- เลขที่หารทั้ง 3 และ 5 ลงตัว แสดง FizzBuzz
- นอกนั้นแสดงเลขปกติ

## สมาชิก
1. ถิรวัฒน์ อุจินา 673380039-7 (Dev)
2. ธนัช พนมเริงไชย 673380041-0 (Refactor)
3. กรมภัฏ พิริยะ 673380262-4 (Tester)
4. วัชรพล ดวงกองเงิน 673380290-9 (Dev)

## การทำงาน
แบ่งเป็น 4 cycle คือ Normal Number, Fizz, Buzz, FizzBuzz

แต่ละ cycle Tester เขียนเทสก่อน แล้ว Dev เขียนโค้ดให้เทสผ่าน จากนั้น Refactor ปรับโค้ด แล้ว Tester รันเทสทั้งหมดอีกรอบ เสร็จแล้วค่อยไป cycle ต่อไป

แต่ละคนทำใน branch ของตัวเอง (ชื่อ_รหัส 4 ตัวท้าย) แล้วเปิด Pull Request เข้า main

รายละเอียดเพิ่มเติมดูได้ที่ AboutMyTeam/TeamWorkFlow.md

## วิธีรันเทส
โค้ดอยู่ใน Project/fizzbuzz (Maven, Java 17)

```
cd Project/fizzbuzz
mvn test
```

หรือเปิดใน VS Code แล้วรันจาก FizzBuzzTest.java ได้เลย
