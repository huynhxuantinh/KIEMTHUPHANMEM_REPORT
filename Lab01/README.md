# Lab 01 – Kiểm thử đơn vị với JUnit

[Báo cáo Word và ảnh kết quả](BaoCao_Lab01.docx)

| Dự án | Nội dung | Kết quả |
| --- | --- | --- |
| [Lab01_JUnit](Lab01_JUnit) | Số chẵn, số nguyên tố và số lớn nhất | 21/21 |
| [Lab01_ThucHanh](Lab01_ThucHanh) | Phép tính, số dương và xử lý chuỗi | 18/18 |

## Chạy kiểm thử

Dùng JDK 24, Apache NetBeans 25 và Maven 3.9.9. Maven tự tải JUnit Jupiter 6.1.1.

Trong NetBeans, chọn **File → Open Project**, mở từng thư mục có `pom.xml` rồi nhấn **Alt + F6**.

Hoặc chạy từ thư mục gốc của repo với `JAVA_HOME` trỏ đến JDK 24.

```shell
mvn -f Lab01/Lab01_JUnit/pom.xml test
mvn -f Lab01/Lab01_ThucHanh/pom.xml test
```

Các ảnh FAIL trong báo cáo minh họa những lần cố ý đặt sai kết quả mong đợi. Mã nguồn ở đây đã sửa lại các phép kiểm tra.
