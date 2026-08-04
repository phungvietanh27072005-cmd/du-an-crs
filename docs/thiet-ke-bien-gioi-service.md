# Thiết kế Biên giới Service (CRS Microservices)

## 1. Danh sách Service
- api-gateway (Port 8080): Điểm vào duy nhất, định tuyến, CORS.
- auth-service (Port 8081, DB: auth_db): Quản lý User, Student, Đăng nhập, JWT.
- course-service (Port 8082, DB: course_db): Quản lý Course, phân trang, số chỗ.
- registration-service (Port 8083, DB: registration_db): Quản lý Đăng ký học phần.

## 2. Nguyên tắc sở hữu dữ liệu (Data Ownership)
- Mỗi service dùng DATABASE RIÊNG, KHÔNG truy cập trực tiếp DB của nhau.
- Muốn lấy/thay đổi dữ liệu service khác phải gọi REST API.

## 3. Bảng định tuyến Gateway (Dự kiến)
- /api/auth/** -> http://localhost:8081
- /api/courses/** -> http://localhost:8082
- /api/registrations/** -> http://localhost:8083
```[cite: 1]

   * **File 2:** Tạo file tên `blueprint-api.md` $\rightarrow$ Mở bằng **Notepad** $\rightarrow$ Dán đoạn nội dung này vào[cite: 1]:

```markdown
# Blueprint API

## 1. auth-service (Port 8081)
- POST /auth/login (Public)
- POST /auth/register (Public)

## 2. course-service (Port 8082)
- GET /courses (Public - Danh sách môn học)
- GET /courses/{id} (Public - Chi tiết môn học)
- POST /courses (ADMIN - Thêm môn)
- PUT /courses/{id} (ADMIN - Sửa môn)
- DELETE /courses/{id} (ADMIN - Xóa môn)
- PATCH /internal/courses/{id}/reserve-seat (Internal - Trừ chỗ)
- PATCH /internal/courses/{id}/release-seat (Internal - Hoàn chỗ)

## 3. registration-service (Port 8083)
- POST /registrations (STUDENT - Đăng ký môn)
- GET /registrations/my (STUDENT - Xem danh sách đã đăng ký)
- DELETE /registrations/{id} (STUDENT/ADMIN - Hủy đăng ký)
```[cite: 1]

---

Bạn kiểm tra lại trên Cốc Cốc xem file IntelliJ IDEA chạy tải được tầm bao nhiêu %/còn mấy phút nữa rồi báo mình nhé!