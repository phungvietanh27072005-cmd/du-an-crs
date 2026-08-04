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

3. Lưu file với tên: `"blueprint-api.md"` (chọn *All Files (*.*)*)[cite: 1].

---

Lưu xong file này là thư mục `docs` chuẩn 100%[cite: 1]! Tiến độ tải lại file IntelliJ của bạn thế nào rồi, đã được nhiều chưa?