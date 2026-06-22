博客系统，无前端，均为后端
##
src/main/java/org/example/bookw/
├── BookwApplication.java          # 启动类
├── entity/                        # 实体类
│   ├── User.java                  # 用户（实现UserDetails）
│   ├── Article.java               # 文章（多对多Tag、多对一Category）
│   ├── Comment.java               # 评论（自关联parent实现楼中楼）
│   ├── Category.java              # 分类
│   └── Tag.java                   # 标签
├── repository/                    # 数据访问层
│   ├── UserRepository.java
│   ├── ArticleRepository.java     # 含搜索、浏览量+1等自定义查询
│   ├── CommentRepository.java     # 含顶级评论、回复查询
│   ├── CategoryRepository.java
│   └── TagRepository.java
├── service/                       # 业务接口
│   ├── UserService.java
│   ├── ArticleService.java
│   ├── CommentService.java
│   ├── CategoryService.java
│   ├── TagService.java
│   ├── RedisService.java          # Redis缓存服务
│   └── impl/                      # 业务实现
│       ├── UserServiceImpl.java
│       ├── ArticleServiceImpl.java
│       ├── CommentServiceImpl.java
│       ├── CategoryServiceImpl.java
│       └── TagServiceImpl.java
├── controller/                    # RESTful控制器
│   ├── AuthController.java        # 登录/注册
│   ├── ArticleController.java     # 文章+分类+标签CRUD
│   ├── CommentController.java     # 评论（含嵌套回复）
│   └── UserController.java        # 用户管理
├── dto/                           # 请求/响应DTO
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── ArticleRequest.java
│   ├── CommentRequest.java
│   └── LoginResponse.java
├── common/                        # 公共组件
│   ├── Result.java                # 统一返回结构
│   ├── BusinessException.java     # 业务异常
│   └── GlobalExceptionHandler.java # 全局异常处理
├── config/                        # 配置类
│   ├── SecurityConfig.java        # Spring Security + JWT + CORS
│   ├── JwtAuthenticationFilter.java # JWT过滤器
│   ├── SwaggerConfig.java         # Knife4j/Swagger
│   ├── CorsConfig.java            # 跨域配置
│   ├── RedisConfig.java           # Redis序列化
│   └── JpaConfig.java             # JPA审计
├── util/
│   └── JwtUtil.java               # JWT工具类
└── cache/
    └── ArticleCacheManager.java   # 文章缓存管理

src/main/resources/
├── application.yml                # 公共配置（默认激活dev）
├── application-dev.yml            # 开发环境
├── application-test.yml           # 测试环境
├── application-prod.yml           # 生产环境
├── logback-spring.xml             # 日志配置（按环境+按天滚动）
└── schema.sql                    # 数据库初始化脚本

根目录/
├── start.sh                      # Linux启动脚本
└── nginx.conf                    # Nginx反向代理配置示例
