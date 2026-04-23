Không có transaction nên các thao tác chạy độc lập.
Khi cập nhật Order = CANCELLED đã được ghi xuống DB, nhưng nếu bước “hoàn kho” lỗi (ví dụ product null), không có rollback() nên dữ liệu bị lệch: đơn đã hủy nhưng kho chưa được cộng lại.

Thiếu các bước quan trọng:

beginTransaction
commit
rollback

→ Mất tính toàn vẹn dữ liệu.