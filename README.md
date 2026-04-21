# Campus Food Festival

一个基于 Spring Boot 的校园外卖点餐项目，包含后台管理、用户端业务、菜品与套餐管理、购物车、订单处理、数据统计、WebSocket 消息推送等能力。

## 项目简介

该项目采用 Maven 多模块结构，核心后端服务集中在 `sky-server` 模块，配套包含公共模块与实体/DTO 模块，适合作为校园外卖、点餐系统、餐饮管理系统类项目的学习与实践样例。

## 技术栈

- Java 8+
- Spring Boot 2.7.3
- MyBatis
- Druid
- MySQL
- Redis
- WebSocket
- Knife4j
- JWT
- PageHelper
- Alibaba OSS
- Maven

## 项目结构

```text
cangqiong_waimai/
└─ sky-take-out/
   ├─ sky-common    # 通用常量、工具类、配置属性、统一返回等
   ├─ sky-pojo      # 实体、DTO、VO 等数据模型
   ├─ sky-server    # 核心后端服务
   ├─ pom.xml       # 父工程
   └─ README.md
```

## 主要功能

### 管理端
- 员工登录与鉴权
- 菜品管理
- 分类管理
- 套餐管理
- 店铺营业状态管理
- 订单管理
- 数据统计与报表导出

### 用户端
- 微信用户登录
- 菜品浏览
- 套餐浏览
- 购物车管理
- 地址簿管理
- 下单与订单查询
- 店铺营业状态查看

### 系统能力
- JWT 登录认证
- Redis 缓存
- WebSocket 实时消息推送
- Excel 报表导出
- OSS 文件上传

## 运行环境

请提前准备以下环境：

- JDK 8 或更高版本
- Maven 3.6+
- MySQL 5.7+/8.x
- Redis

## 启动方式

### 1. 克隆仓库

```bash
git clone https://github.com/zykkk-power/Campus-Food-Festival.git
cd Campus-Food-Festival
```

> 如果你本地目录名称仍是 `sky-take-out`，直接进入该目录也可以。

### 2. 安装依赖并打包

```bash
mvn clean install
```

### 3. 配置环境变量

项目中的敏感配置已经改为环境变量读取，请根据本地环境配置以下变量：

#### 数据库
- `SKY_DATASOURCE_DRIVER_CLASS_NAME`
- `SKY_DATASOURCE_HOST`
- `SKY_DATASOURCE_PORT`
- `SKY_DATASOURCE_DATABASE`
- `SKY_DATASOURCE_USERNAME`
- `SKY_DATASOURCE_PASSWORD`

#### Redis
- `SKY_REDIS_HOST`
- `SKY_REDIS_PORT`
- `SKY_REDIS_PASSWORD`
- `SKY_REDIS_DATABASE`

#### 阿里云 OSS
- `SKY_ALIOSS_ENDPOINT`
- `SKY_ALIOSS_ACCESS_KEY_ID`
- `SKY_ALIOSS_ACCESS_KEY_SECRET`
- `SKY_ALIOSS_BUCKET_NAME`

#### 微信
- `SKY_WECHAT_APPID`
- `SKY_WECHAT_SECRET`

#### 其他
- `SKY_SHOP_ADDRESS`
- `SKY_BAIDU_AK`

### 4. 启动后端服务

进入项目根目录后执行：

```bash
mvn spring-boot:run -pl sky-server
```

或者在 IDE 中直接运行：

- `com.sky.SkyApplication`

## 配置说明

核心配置文件位置：

- `sky-server/src/main/resources/application.yml`
- `sky-server/src/main/resources/application-dev.yml`

其中：
- `application.yml` 负责主配置与占位引用
- `application-dev.yml` 负责本地开发环境变量映射示例

## 接口与文档

项目已集成 Knife4j，启动成功后可根据本地配置访问接口文档页面。

常见访问地址示例：

```text
http://localhost:8080/doc.html
```

## 注意事项

- 本仓库已移除明文敏感信息，运行前请自行配置环境变量
- `target/`、IDE 配置和本地运行产物已通过 `.gitignore` 排除
- 若你同时维护前端或 Nginx 静态资源，建议按独立目录或独立仓库管理，避免与后端源码混杂

## 后续优化建议

- 增加前端项目说明和联调文档
- 增加 Docker / Docker Compose 部署文件
- 增加数据库初始化脚本说明
- 增加单元测试与接口测试
- 增加 GitHub Actions 持续集成流程

## License

如需开源，建议补充 `LICENSE` 文件，例如 MIT License。
