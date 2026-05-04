# SS15 - Transport Management

Project Spring Boot quản lý phương tiện vận tải theo loại dịch vụ.

## Công nghệ
- Java 17
- Spring Boot 3.4.5
- Gradle
- Thymeleaf
- Spring Data JPA
- MySQL
- Lombok
- Validation
- Devtools

## Database
Tên database tự tạo: `ss15_spring_data_jpa`

Cấu hình trong `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/ss15_spring_data_jpa?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=23022006
```

Nếu MySQL của bạn chạy cổng 3306 thì đổi `3307` thành `3306`.

## Chạy project
```bash
gradle bootRun
```

Mở trình duyệt:
```text
http://localhost:8080
```

## Chức năng đã làm
- Tạo Entity ServiceCategory và Vehicle
- Quan hệ OneToMany / ManyToOne
- Seed dữ liệu mẫu bằng CommandLineRunner
- Danh sách + phân trang, mỗi trang 5 phương tiện
- Thêm mới ServiceCategory
- Thêm mới Vehicle + upload ảnh
- Cập nhật ServiceCategory và Vehicle
- Xóa có confirm popup
- Validation và hiển thị lỗi màu đỏ dưới từng trường

## Chức năng không làm
- Không làm phần nâng cao: tìm kiếm đa tiêu chí, lọc, giữ query trên URL, transaction nâng cao.
