# PaperReader 论文阅读助手

用户上传 PDF 论文，系统解析后做摘要、翻译、基于原文的问答。

## 技术栈

- 后端：Spring Boot 4 + MyBatis + MySQL 8
- 前端：Vue 3 + Vite + Element Plus + Axios
- 接口文档：springdoc-openapi（Swagger UI）

## 如何运行

### 后端（端口 8080）

```bash
mvn spring-boot:run
```

### 前端（端口 5173）

```bash
cd frontend && npm install && npm run dev
```

### 接口文档

浏览器打开 http://localhost:8080/swagger-ui.html

## 分支说明

- `main`：主干
- `feature/ci`：CI 配置（GitHub Actions + schema 初始化 + PR 模板）
