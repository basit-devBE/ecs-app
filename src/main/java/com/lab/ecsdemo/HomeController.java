package com.lab.ecsdemo;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    private static final String PAGE = """
            <!DOCTYPE html>
            <html lang="en">
            <head>
              <meta charset="UTF-8">
              <meta name="viewport" content="width=device-width, initial-scale=1.0">
              <title>ECS CI/CD Lab</title>
              <style>
                * { box-sizing: border-box; margin: 0; padding: 0; }
                body {
                  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
                  background: #0f1117;
                  color: #e2e8f0;
                  display: flex;
                  align-items: center;
                  justify-content: center;
                  min-height: 100vh;
                }
                .card {
                  background: #1a1d27;
                  border: 1px solid #2d3748;
                  border-radius: 12px;
                  padding: 48px 64px;
                  text-align: center;
                  max-width: 480px;
                }
                .badge {
                  display: inline-block;
                  background: #1a56db;
                  color: #fff;
                  font-size: 11px;
                  font-weight: 600;
                  letter-spacing: 1.2px;
                  text-transform: uppercase;
                  padding: 4px 12px;
                  border-radius: 20px;
                  margin-bottom: 24px;
                }
                h1 { font-size: 2rem; font-weight: 700; margin-bottom: 8px; }
                h2 { font-size: 1.1rem; color: #94a3b8; font-weight: 400; }
                .divider { margin: 28px auto; border: none; border-top: 1px solid #2d3748; width: 60%; }
                .meta { font-size: 0.8rem; color: #4a5568; }
              </style>
            </head>
            <body>
              <div class="card">
                <span class="badge">AWS ECS Fargate</span>
                <h1>Abdul Basit Mohammed v1</h1>
                <h2>ECS CI/CD Lab</h2>
                <hr class="divider">
                <p class="meta">Deployed via CodeDeploy Blue/Green &bull; Powered by Amazon ECS on Fargate</p>
              </div>
            </body>
            </html>
            """;

    @GetMapping("/")
    public ResponseEntity<String> home() {
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(PAGE);
    }
}
