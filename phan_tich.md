3 lý do tuyệt đối không dùng System.out.println() trên Production:
1. Không thể phân loại và lọc mức độ nghiêm trọng (Log Levels): Không có cách nào phân biệt được đâu là INFO, WARN hay ERROR, dẫn đến việc khó tìm lỗi.
2. Không hỗ trợ ghi ra file hay luân chuyển file (Log Rotation): Dữ liệu in ra console sẽ mất khi server restart và không thể giới hạn dung lượng lưu trữ, gây nguy cơ đầy ổ cứng.
3. Không cung cấp ngữ cảnh (Context) tự động: System.out.println() không tự in ra thời gian (timestamp), thread, class hoặc requestId, làm việc truy vết luồng xử lý rất khó khăn. Ngoài ra, việc dùng phép cộng chuỗi làm giảm hiệu năng của hệ thống.
