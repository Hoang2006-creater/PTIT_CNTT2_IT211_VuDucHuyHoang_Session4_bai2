
Tiêu chí	POST	PUT
Mục đích	
Tạo mới một tài nguyên trong hệ thống. Server sẽ sinh ra id hoặc định danh.	Cập nhật hoặc thay thế một tài nguyên đã tồn tại (thường với id đã biết).
Idempotent (tính lặp lại)	
Không idempotent: gọi nhiều lần sẽ tạo nhiều bản ghi khác nhau.	Idempotent: gọi nhiều lần với cùng dữ liệu sẽ cho cùng một kết quả (ghi đè).
Khi nào dùng	
Khi client gửi dữ liệu để tạo mới (ví dụ: tạo đơn hàng, tạo user).	Khi client muốn cập nhật toàn bộ hoặc thay thế tài nguyên đã có (ví dụ: sửa thông tin đơn hàng với orderId cụ thể).