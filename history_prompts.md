# NHẬT KÝ PROMPT ENGINEERING - DỰ ÁN TECHNOVA SMART E-SHOP

## Giai đoạn 1: Phân tích Nghiệp vụ (Business Analysis)

### Prompt 1: Bóc tách yêu cầu hệ thống
**User:**
Bạn là một Senior Business Analyst (BA) có hơn 10 năm kinh nghiệm trong ngành thương mại điện tử. Tôi sẽ cung cấp cho bạn bản ghi chép yêu cầu thô từ buổi họp với Giám đốc công ty bán lẻ TechNova. Hãy giúp tôi phân tích, bóc tách và chuẩn hóa yêu cầu này thành 3 phần rõ ràng:
1. Các tác nhân (Actors).
2. Yêu cầu chức năng (Functional Requirements - FR).
3. Yêu cầu phi chức năng (Non-functional Requirements - NFR).

Bản ghi chép: "Tôi muốn một cái hệ thống web để bán hàng. Khách hàng có thể lên đó xem điện thoại, laptop, bỏ vào giỏ hàng rồi thanh toán. Cơ mà trước khi mua họ phải đăng ký tài khoản và đăng nhập nhé. Hệ thống phải bảo mật, không được để lộ thông tin khách. Về phần nhân viên của tôi, họ cần một trang quản trị (Admin). Trong đó, nhân viên kho thì chỉ được thêm, sửa, xóa sản phẩm. Còn quản lý (Manager) thì được xem thống kê doanh thu và cấp quyền cho nhân viên khác. Khách hàng tuyệt đối không được mò vào trang của Admin. Hệ thống sau này dự kiến có hàng chục ngàn người truy cập cùng lúc nên API phải chạy nhanh, cơ sở dữ liệu không được sập."

---

### Prompt 2: Thiết kế sơ đồ Mermaid
**User:**
Tuyệt vời. Bây giờ dựa trên các tác nhân và chức năng trên, hãy sinh cho tôi 2 đoạn mã Mermaid độc lập để vẽ:
1. Sơ đồ Use Case tổng quan phân quyền rõ rệt.
2. Sơ đồ quan hệ thực thể (ERD) gồm các bảng: users, roles, products, orders, order_items. Thiết kế chuẩn hóa (1-N, N-N), có đầy đủ PK, FK.

---

## Giai đoạn 2: Phát triển Backend API (Spring Boot)

### Prompt 3: Thiết kế Entity và giải quyết lỗi N+1
**User:**
Hãy đóng vai một chuyên gia Spring Boot / Java Architect. Viết các lớp Entity JPA cho cấu trúc ERD trên. Yêu cầu bắt buộc: Sử dụng FetchType.LAZY cho các mối quan hệ `@ManyToMany` và `@OneToMany` để tối ưu hiệu năng. Viết thêm tầng Repository sử dụng `@EntityGraph` để giải quyết triệt để bài toán N+1 Query khi tìm kiếm User kèm theo Roles của họ.

### Prompt 4: Cấu hình Spring Security 6 và JWT
**User:**
Hãy viết lớp cấu hình Spring Security 6 và JWT. Yêu cầu phân quyền nghiêm ngặt:
- `/api/v1/public/**`: Không cần đăng nhập.
- `/api/v1/admin/products/**`: Quyền STAFF hoặc MANAGER.
- `/api/v1/admin/users/**`: Chỉ quyền MANAGER.
  Đặc biệt, cấu hình Custom Exception để khi gặp lỗi 401 (chưa đăng nhập) hoặc 403 (sai quyền), hệ thống phải trả về dữ liệu định dạng JSON chứ không trả về trang lỗi mặc định của Spring.