Sơ đồ phân lớp xử lý:
Client (Postman)

        ↓ HTTP Request

Controller
(TransactionController)
- Nhận request
- Mapping API
- Gọi service

        ↓

AOP Layer
(TransactionAspect)
- Validate amount âm
- Validate ví nhận
- Chặn giao dịch > 10,000 USD
- Ghi log

        ↓

Service
(TransactionService)
- Chỉ chứa logic cốt lõi
- Không validation
- Không log
- Không try-catch

        ↓ throw Exception

GlobalExceptionHandler
- Gom lỗi
- Trả JSON chuẩn HTTP 400

Tầng Controller nhận request, mapping endpoint, gọi service.
Tầng AOP làm toàn bộ cross-cutting concern:
-Validation
+amount âm thì lỗi
+ví < 5 ký tự thì lỗi
-Risk Control
+10000 USD thì HighRiskException
-Logging
+log request
+log thành công/thất bại
Tầng Service giữ logic lõi return "Giao dịch thành công" 