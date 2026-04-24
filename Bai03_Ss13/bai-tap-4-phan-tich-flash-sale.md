# Bài tập 4 - Chốt đơn Flash Sale

- **Input**: `productId`, `buyerName`, `quantity`.
- **Output**: tạo đơn và trừ kho, hoặc báo `Hết hàng`.
- Dùng **Pessimistic Write Lock** để khóa dòng sản phẩm khi mua.
- Transaction chỉ cho một luồng cập nhật tồn kho tại một thời điểm.
- `@Version` hỗ trợ phát hiện tranh chấp cập nhật.
- Nếu thiếu hàng hoặc lỗi lock, rollback ngay.
- Trả lỗi thân thiện: `Hệ thống đang bận, vui lòng thử lại sau`.
- Kết quả: tránh bán lố khi nhiều người bấm mua cùng lúc.

