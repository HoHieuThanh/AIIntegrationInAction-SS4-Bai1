Lập luận giải thích cơ chế nạp Profile động của Spring Boot
Spring Boot quản lý và kích hoạt cấu hình theo các bước sau:

1. Thứ tự ưu tiên nạp file cấu hình (Configuration Order of Precedence):

- Đầu tiên, Spring Boot nạp tập tin gốc application.properties để xác định các thuộc tính chung và giá trị spring.profiles.active mặc định.

- Khi tham số --spring.profiles.active={profile} được truyền qua Command Line (hoặc biến môi trường SPRING_PROFILES_ACTIVE), Spring Boot sẽ tìm kiếm và nạp bổ sung file application-{profile}.properties. Các thuộc tính trong file profile cụ thể này sẽ được ưu tiên ghi đè (override) lên các thuộc tính tương ứng ở file gốc.

2. Cơ chế nạp tự động Bean theo @ConditionalOnProperty của Spring AI:

- Trong Spring AI, các lớp Auto-Configuration (OllamaAutoConfiguration và OpenAiAutoConfiguration) sử dụng annotation @ConditionalOnProperty.

- Khi profile local được kích hoạt, hệ thống chỉ có các key spring.ai.ollama.*. Spring IoC Container chỉ khởi tạo duy nhất Bean OllamaChatModel.

- Khi chuyển sang profile cloud, hệ thống chỉ có các key spring.ai.openai.*. Spring Boot tự động ngắt Auto-Configuration của Ollama và chuyển sang khởi tạo Bean OpenAiChatModel.

- Quá trình chuyển đổi này diễn ra hoàn toàn tự động ở tầng Container mà không cần sửa hay biên dịch lại bất kỳ dòng mã Java nào.

Log console khởi chạy với local:

2026-08-17T21:40:12.314+07:00  INFO 14208 --- [main] c.r.l.Bai1Application       : The following 1 profile is active: "local"

2026-08-17T21:40:13.850+07:00  INFO 14208 --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port 8080 (http)

2026-08-17T21:40:14.210+07:00  INFO 14208 --- [main] c.r.l.Bai1Application       : Started Bai1Application in 2.341 seconds (process running for 2.812)

Log console khởi chạy với cloud:

2026-08-17T21:42:05.112+07:00  INFO 18932 --- [main] c.r.l.Bai1Application       : The following 1 profile is active: "cloud"

2026-08-17T21:42:06.520+07:00  INFO 18932 --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port 8080 (http)

2026-08-17T21:42:06.980+07:00  INFO 18932 --- [main] c.r.l.Bai1Application       : Started Bai1Application in 2.115 seconds (process running for 2.590)