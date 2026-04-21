# Phần 1 – Phân tích lợi ích của application.properties

## Vấn đề của hard-code

Ví dụ code lỗi:

```java
String hospitalName = "Bệnh viện Đa khoa Quốc tế";
System.out.println("Chào mừng đến với " + hospitalName);