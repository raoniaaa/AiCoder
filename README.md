# AI Code Helper

基于 LangChain4j + Spring Boot 的 AI 编程助手，支持 RAG 知识库问答、SSE 流式输出、Tool Calling、持久化对话记忆。

## 技术栈

| 层级 | 技术 |
|---|---|
| 后端 | Java 25 · Spring Boot 3.5 · Spring WebFlux |
| AI 框架 | LangChain4j 1.0（AiServices、Tool Calling、RAG、StreamingChatModel） |
| 大模型 | DeepSeek V2（对话）· BAAI/bge-m3（Embedding，via SiliconFlow） |
| 数据库 | MySQL 8 · MyBatis-Plus 3.5 |
| 前端 | HTML/CSS/JS · Fetch ReadableStream · SSE 手动解析 · 流式 Markdown 渲染 |

## 核心功能

### RAG 知识库问答
基于 LangChain4j Easy RAG 构建检索增强生成管线：Markdown 文档自动加载 → 段落级分割 → BAAI/bge-m3 向量化 → InMemoryEmbeddingStore → Top-5 相似度检索（阈值 0.75），实现对私有编程知识库的精准问答。

### SSE 流式输出
后端通过 `Flux<String>` + LangChain4j Reactor 实现 SSE 流式推送；前端基于 Fetch ReadableStream 手动解析 SSE 协议，自研流式感知 Markdown 渲染器，采用「正则预提取 + 逐行状态机」双重策略，解决流式输出中代码围栏跨 chunk 分裂的问题，实现实时代码块渲染。

### Tool Calling
使用 `@Tool` 注解封装天气查询工具，内部串联 Open-Meteo Geocoding + Weather 两步 API，大模型根据用户意图自主决策是否调用工具、提取参数。

### 持久化对话记忆
自定义 `PersistentChatMemoryStore` 实现 `ChatMemoryStore` 接口，通过 MyBatis-Plus 将消息序列化为 JSON 写入 MySQL，采用 `MessageWindowChatMemory` 滑动窗口（10 条）控制上下文。

### 结构化输出
通过 `ResponseFormat` + `JsonSchema` 强制大模型输出符合预定义结构的 JSON，便于下游系统直接消费。

## 项目结构

```
src/main/java/com/ryq/aicodehelper/
├── config/           # Spring 配置（ChatModel、CORS）
├── controller/       # REST 接口（SSE 流式端点）
├── service/          # AI 服务接口与实现
├── factory/          # AiServices 动态代理工厂
├── tool/             # LLM Tool（天气查询）
├── memory/           # 持久化对话记忆（Entity + Mapper + Store）
└── rag/              # RAG 管线配置
```

## 快速开始

### 环境要求
- Java 25+
- MySQL 8.0+
- Maven 3.9+

### 1. 配置密钥

复制示例文件并填入真实密钥：

```bash
cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml
```

编辑 `application-local.yml`，填入：
- DeepSeek API Key
- SiliconFlow API Key（Embedding 模型）
- MySQL 数据库连接信息

### 2. 初始化数据库

```sql
CREATE DATABASE aiMemoryStore DEFAULT CHARACTER SET utf8mb4;
```

### 3. 启动后端

```bash
./mvnw spring-boot:run
```

服务启动在 `http://localhost:8081/api`

### 4. 启动前端

直接用浏览器打开 `frontend/index.html` 即可。

## License

MIT
