# SOFTWARE REQUIREMENTS SPECIFICATION (SRS)
## Hệ thống: Smart E-Shop (Shop AI) - TechNova
**Chuẩn cấu trúc:** IEEE Std 830-1998

---

## 1. INTRODUCTION (GIỚI THIỆU)
### 1.1 Purpose (Mục đích)
Tài liệu này đặc tả toàn bộ yêu cầu chức năng và phi chức năng cho hệ thống Web Service "Smart E-Shop" của Công ty bán lẻ TechNova, phục vụ cho việc chuyển đổi số từ quản lý thủ công sang hệ thống tự động.

### 1.2 Scope (Phạm vi)
Hệ thống bao gồm phân hệ trang bán hàng dành cho Khách hàng công cộng và phân hệ Quản trị (Admin) bảo mật dành cho Nhân viên kho và Quản lý công ty.

---

## 2. OVERALL DESCRIPTION (MÔ TẢ TỔNG QUAN)
### 2.1 Product Perspective (Bối cảnh hệ thống)
Hệ thống hoạt động theo mô hình độc lập, cung cấp các RESTful API backend bằng Spring Boot kết nối tới cơ sở dữ liệu MySQL.

### 2.2 User Classes and Characteristics (Tác nhân hệ thống)
*   **Khách hàng (Customer):** Người dùng vãng lai hoặc đã đăng ký, có quyền xem sản phẩm, quản lý giỏ hàng và đặt hàng.
*   **Nhân viên kho (Staff):** Nhân sự phòng kho, có quyền cập nhật danh mục và thông tin sản phẩm.
*   **Quản lý (Manager):** Cấp điều hành, có toàn quyền hệ thống, xem thống kê doanh thu và phân bổ quyền hạn nhân sự.

### 2.3 Operating Environment (Môi trường vận hành)
*   Backend: Java 17+, Spring Boot 3.x.
*   Database: MySQL 8.x.

---

## 3. SYSTEM FEATURES (CÁC TÍNH NĂNG CHÍNH)

### 3.1 Sơ đồ Use Case Tổng Quan
```mermaid
graph TD
    Customer((Khách hàng)) -->|Xem Sản Phẩm| UC1(Xem Điện thoại/Laptop)
    Customer -->|Đăng ký/Đăng nhập| UC2(Quản lý Tài khoản)
    Customer -->|Mua hàng| UC3(Thêm Giỏ hàng & Thanh toán)

    Staff((Nhân viên kho)) -->|Quản lý Kho| UC4(Thêm/Sửa/Xóa Sản phẩm)
    
    Manager((Quản lý)) -->|Quản trị| UC4
    Manager -->|Báo cáo| UC5(Xem Thống kê Doanh thu)
    Manager -->|Phân quyền| UC6(Cấp quyền Nhân viên)

    style UC4 fill:#f9f,stroke:#333
    style UC5 fill:#bbf,stroke:#333
    style UC6 fill:#bbf,stroke:#333