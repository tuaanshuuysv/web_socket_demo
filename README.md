

Starter chat hỗ trợ khách hàng bằng Spring Boot WebSocket/STOMP + MySQL, \

## Chạy nhanh
1. Tạo database `ws_support_chat` 
2. Sửa `src/main/resources/application.yml` cho đúng user/pass MySQL.
3. `mvn spring-boot:run` hoặc chạy `Application` trong STS.
4. Mở `http://localhost:8080/index.html` và thử chat theo ticket.

## API
- WebSocket endpoint: `/ws` (có SockJS fallback)
- Gửi tin: `/app/support/{ticketId}/send`
- Nhận tin: `/topic/support/{ticketId}`
- Mở ticket: `POST /api/tickets/open?subject=...&customerUsername=...`
