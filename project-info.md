### DB Setup


CREATE USER 'rxadmin'@'%' IDENTIFIED BY 'rxadmin';
GRANT ALL PRIVILEGES ON optumrx.* TO 'rxadmin'@'%';
FLUSH PRIVILEGES;


Caused by: java.sql.SQLSyntaxErrorException: Access denied for user 'rxadmin'@'%' to database 'optumrx'

GRANT ALL PRIVILEGES ON optumrx.* TO 'rxadmin'@'%';
FLUSH PRIVILEGES;


### API Info

http://localhost:8080/swagger-ui/index.html

-- Add Extra Response Entity

package com.example.demo.payload;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    public ApiResponse(boolean success, String message, T data) {
        this(success, message, data, LocalDateTime.now());
    }
}


## Logging : Production-Grade Logging Setup

| Aspect                             | Details                                                                                                  |
| ---------------------------------- | -------------------------------------------------------------------------------------------------------- |
| 📄 **Structured logs**             | JSON or key-value logs that can be parsed in cloud observability platforms (ELK, Loki, CloudWatch, etc.) |
| 📦 **Centralized request logging** | Log incoming requests and outgoing responses using `HandlerInterceptor`                                  |
| ⚙️ **Exception logging**           | Log all exceptions with stack traces using `@ControllerAdvice`                                           |
| 🧠 **Contextual metadata**         | Include request ID, user ID, IP, etc. in logs using **MDC (Mapped Diagnostic Context)**                  |
| ☁️ **Cloud-ready formats**         | Compatible with GCP, AWS, Azure logging backends                                                         |
| 💡 **Best practices**              | No sensitive data in logs, log levels, avoid duplicate logging, use slf4j                                |


