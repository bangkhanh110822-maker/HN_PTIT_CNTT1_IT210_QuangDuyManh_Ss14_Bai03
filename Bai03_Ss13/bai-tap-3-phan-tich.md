# Bài tập 3 - Logic Đơn thuốc và Cascade

## 1) Vì sao thiếu `CascadeType.ALL` gây `TransientObjectException`?

`Prescription` là entity cha, `PrescriptionDetail` là entity con.
Khi gọi `session.save(prescription)`, nếu `details` chứa các object con chưa được lưu (transient) mà không có cascade, Hibernate chỉ lưu cha và không tự lưu con.

Đến lúc flush, Hibernate thấy cha đang tham chiếu con chưa persist nên ném lỗi:
`TransientObjectException: object references an unsaved transient instance`.

`CascadeType.ALL` giúp thao tác lưu/xóa từ cha lan xuống con, nên lưu đơn mới sẽ lưu luôn toàn bộ chi tiết.

## 2) Vì sao nên dùng `FetchType.LAZY` cho danh sách chi tiết?

Dùng `LAZY` để chỉ tải `details` khi thật sự cần, giúp:
- Giảm dữ liệu tải thừa
- Tối ưu hiệu năng và bộ nhớ
- Hạn chế truy vấn không cần thiết

## 3) Mapping áp dụng

- `Prescription`:
  - `@OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)`
- `PrescriptionDetail`:
  - `@ManyToOne(fetch = FetchType.LAZY, optional = false)`
  - `@JoinColumn(name = "prescription_id", nullable = false)`

## 4) Kết quả nghiệp vụ

- Lưu đơn thuốc mới: tự động lưu các dòng chi tiết
- Xóa đơn thuốc: xóa toàn bộ chi tiết liên quan
