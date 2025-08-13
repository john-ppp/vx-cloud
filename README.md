# 工程核心逻辑分析

## 模块划分
- **vx-auth**：认证服务，负责用户认证和权限管理。
- **vx-company**：公司服务，处理公司相关业务逻辑。
- **vx-gateway**：网关服务，作为API入口，负责请求路由和鉴权。
- **vx-user**：用户服务，管理用户信息。
- **vx-common**：公共模块，提供通用工具和异常处理。

## 技术栈
- **Spring Boot**：基础框架。
- **Spring Cloud**：服务注册与发现（`@EnableDiscoveryClient`）。
- **Feign**：服务间通信（`@EnableFeignClients`）。
- **MyBatis**：ORM框架（`@MapperScan`）。
- **JWT**：无状态鉴权（`JwtUtil`）。

## 核心功能
### 认证服务 (`vx-auth`)
- 提供用户登录、权限管理功能。
- 依赖 `JwtUtil` 生成和验证Token。

### 网关服务 (`vx-gateway`)
- 全局过滤器 `AuthFilter` 校验请求Token。
- 校验失败返回401状态码。

### 用户服务 (`vx-user`)
- 用户信息的增删改查。

### 公司服务 (`vx-company`)
- 公司相关业务逻辑。

### 公共模块 (`vx-common`)
- **JwtUtil**：生成和解析JWT Token。
- **GlobalExceptionHandler**：统一异常处理。
- **Feign客户端**：如 `UserFeignClient`。

## 关键实现
1. **JWT鉴权**
   - 动态生成密钥，支持Token生成和解析。
2. **网关鉴权**
   - 拦截请求，校验Token合法性。
3. **服务间通信**
   - 通过Feign客户端实现跨服务调用。

## 总结
工程采用微服务架构，各模块职责明确，通过网关统一入口，JWT实现无状态鉴权，公共模块提供通用能力。