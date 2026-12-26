# ZTE F6601P Manager for Android (Custom Fork)

> Bản tùy biến (fork) từ mã nguồn [baolich2/zte-mesh-manager](https://github.com/baolich2/zte-mesh-manager) (`v0.8.8`), tập trung tối ưu giao diện, biểu tượng và hình ảnh thiết bị cho dòng **ZTE F6601P (Viettel)**.

## Các thay đổi trong bản này

- **Cập nhật nhận diện ứng dụng:** Đổi tên hiển thị thành **ZTE F6601P Manager** và thay biểu tượng ứng dụng (app icon) mới.
- **Thay hình ảnh thiết bị (`app-node-icon.png`):** Thay icon router nền đen mặc định bằng ảnh thực tế **ZTE F6601P** (tối ưu chuẩn `192×192 px`) hiển thị tại các thẻ thiết bị và sơ đồ.
- **Tùy chỉnh giao diện:** Làm mới giao diện `index.html` theo phong cách sáng, gọn gàng và dễ quan sát hơn trên màn hình điện thoại.
- **Tự động build APK qua GitHub Actions:** Hỗ trợ biên dịch file APK trực tiếp trên cloud (Java 17, Gradle 8.9) mà không cần cài đặt Android Studio nặng trên máy tính.

## Các loại Router được hỗ trợ

Kế thừa danh sách cấu hình mặc định từ dự án gốc:

| Loại Router | Firmware | Địa chỉ HTTPS mặc định | Tài khoản mặc định |
| :--- | :--- | :--- | :--- |
| **F6601P** | `Viettel` | `https://192.168.1.1/` | `admin` |
| HV3601P v9.3 | `FPT` | `https://192.168.1.2/` | `admin` |
| F6600P | `FPT` | `https://192.168.1.1/` | `admin` |
| H196A / HV3601P v9.3 | `Brazil` | `https://192.168.1.1/` | `multipro` |
| F6201B | `FPT` | `https://192.168.1.1/` | `admin` |

> Lưu ý: Bạn có thể đổi địa chỉ IP và tài khoản đăng nhập cho khớp với cấu hình thực tế (ví dụ IP nội bộ của router tại nhà).

## Tính năng chính

- **Tổng quan:** Xem trạng thái Controller, Agent, Access Point và các Client đang kết nối.
- **Sơ đồ kết nối (Topology):** Hiển thị cấu trúc Mesh giữa Controller và Agent, Backhaul, Link Speed, RSSI (nếu có) và số lượng Client.
- **Thông tin Node & Quản lý Client:** Xem chi tiết IP, MAC, vai trò của từng AP; cây phân cấp AP – Client, hỗ trợ tìm kiếm, lọc và đổi tên thiết bị.
- **Mạng nội bộ (Local Network):** Xem trạng thái LAN/WLAN, cấu hình sóng Wi-Fi, SSID và các cổng LAN.
- **Công cụ & Thông tin Router:** Quản lý phiên đăng nhập, đồng bộ dữ liệu tự động và khởi động lại Router (không tích hợp Factory Reset để tránh mất cấu hình nhà mạng).
- **Đa ngôn ngữ:** Tiếng Việt, tiếng Anh và tiếng Trung giản thể.

## Cách build APK

### Cách 1: Build online bằng GitHub Actions (khuyên dùng)
1. Vào tab **Actions** trên repo này.
2. Chọn workflow build APK → bấm **Run workflow**.
3. Chờ quá trình biên dịch hoàn tất, tải file **APK artifact** về cài đặt lên điện thoại.

### Cách 2: Biên dịch bằng Android Studio
1. Tải và giải nén mã nguồn.
2. Mở thư mục gốc (chứa `settings.gradle.kts`) bằng Android Studio và chờ Gradle Sync.
3. Chọn **Build → Build APK(s)**.
4. Cấu hình gốc: Android Gradle Plugin `8.7.3`, Kotlin `2.0.21`, compile SDK `35`, Java/JVM target `17`.

## Tuyên bố miễn trừ trách nhiệm & Lời cảm ơn

Đây là dự án cộng đồng phi thương mại, không liên kết hoặc được ZTE Corporation xác nhận/tài trợ.

- Mã nguồn gốc: [zte-mesh-manager](https://github.com/baolich2/zte-mesh-manager) của **baolich2**.
- Dự án tham khảo từ [zte_tracker](https://github.com/juacas/zte_tracker) (**juacas**) và [zte-tracker-bot](https://github.com/ppptran/zte-tracker-bot) (**ppptran**).

## Giấy phép

Phát hành theo giấy phép **PolyForm Noncommercial License 1.0.0** (chỉ sử dụng, chỉnh sửa và phân phối cho mục đích phi thương mại). Xem chi tiết tại file [LICENSE](LICENSE).
