# Phân tích

Việc chèn code tính thời gian thủ công bằng `System.currentTimeMillis()` trực tiếp vào `TransactionService` vi phạm nguyên tắc **Separation of Concerns**.

Hiểu đơn giản, nguyên tắc này yêu cầu mỗi phần của chương trình chỉ nên làm đúng nhiệm vụ chính của nó. `TransactionService` là lớp service nên chỉ cần tập trung xử lý nghiệp vụ, ví dụ như xử lý thanh toán.

Nếu viết thêm code đo thời gian và ghi log ngay trong service, lớp này phải làm thêm việc không thuộc nghiệp vụ chính. Điều đó làm code dài hơn, khó đọc hơn và dễ bị lặp lại ở nhiều phương thức khác.

Việc này cũng liên quan đến nguyên tắc **Single Responsibility Principle** trong SOLID. Nghĩa là một lớp chỉ nên có một trách nhiệm chính. `TransactionService` không nên vừa xử lý thanh toán, vừa tự đo thời gian chạy.

Cách tốt hơn là dùng Aspect với `@Around Advice`. Khi đó, logic đo thời gian được tách riêng ra một nơi khác, còn service chỉ giữ phần xử lý nghiệp vụ.
