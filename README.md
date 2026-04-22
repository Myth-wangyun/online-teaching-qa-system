# 📚 线上智能答疑解惑系统

> 基于 Spring Boot + Vue 的课程答疑平台，集成智能助手，实现师生高效互动。

![Java](https://img.shields.io/badge/Java-11-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.5.6-brightgreen)
![Vue](https://img.shields.io/badge/Vue-2.x-4fc08d)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange)
![License](https://img.shields.io/badge/License-MIT-green)

## 📌 项目简介

本系统旨在解决传统答疑方式效率低、记录难保存的问题，提供在线提问、解答、互动交流及智能助手辅助答疑等功能。系统采用 B/S 架构，分为管理员、教师、学生三种角色，实现了课程答疑的信息化、智能化。

## ✨ 主要功能

### 👨‍🏫 管理员
- 学生信息管理（增删改查）
- 教师信息管理
- 科目类型管理
- 问题与回答审核
- 交流区内容管理
- 系统基础配置

### 👩‍🏫 教师
- 查看学生提问列表
- 撰写、编辑、删除回答
- 管理个人教学信息（学科、课时）
- 关注感兴趣的问题或学生
- 收藏重要解答或资料

### 👨‍🎓 学生
- 提交问题（包含标题、描述、科目分类）
- 查看教师回答并评分/留言
- 关注教师或热门问题
- 参与交流区讨论
- **智能答疑助手**：自动回复常见问题，补充教师未及时回答的疑问

## 🛠 技术栈

| 层次       | 技术                                                         |
| ---------- | ------------------------------------------------------------ |
| 后端框架   | Spring Boot 2.5.6                                            |
| 前端框架   | Vue 2.x + Element UI                                         |
| 数据库     | MySQL 8.0                                                    |
| 构建工具   | Maven（后端）、npm（前端）                                   |
| 智能助手   | 集成自然语言处理接口（可替换为百度AI / 讯飞 / 自定义规则）   |

## 📦 快速开始

### 环境要求
- JDK 1.8+
- MySQL 8.0+
- Maven 3.6+
- Node.js 12+

### 1. 克隆项目
```bash
git clone https://github.com/你的用户名/online-intelligent-qa-system.git
cd online-intelligent-qa-system
2. 数据库配置
创建数据库 qa_system（字符集 utf8mb4）

导入根目录下的 sj.sql 文件

修改后端配置文件 back/src/main/resources/application.yml 中的数据库连接信息（用户名、密码）

3. 启动后端
bash
cd back
mvn clean package
java -jar target/qa-system.jar
后端默认运行在 http://localhost:8080

4. 启动前端
bash
cd front
npm install
npm run serve
前端默认运行在 http://localhost:8081

5. 访问系统
学生端/教师端/管理员端通过不同账号登录（初始账号见数据库 users 表）

🤖 智能答疑助手说明
系统内置了一个轻量级智能助手，基于关键词匹配或调用第三方API（如百度UNIT、图灵机器人）。当教师未能及时回复时，助手会根据问题库中的常见问题自动给出答案。你可以在 back/src/main/java/com/qa/service/IntelligentService.java 中替换为真实的AI接口。

📁 项目结构
text
├── back                     # 后端 Spring Boot 项目
│   ├── src/main/java       # Java 源代码
│   ├── src/main/resources  # 配置文件、mapper
│   └── pom.xml
├── front                    # 前端 Vue 项目
│   ├── src                 # 组件、页面、路由
│   ├── public
│   └── package.json
├── sj.sql                   # 数据库初始化脚本
└── README.md
🔧 后续改进方向
接入微信/支付宝支付（用于付费课程答疑）

增加 WebSocket 实时消息推送

使用 Redis 缓存热门问题

部署到云服务器（阿里云/腾讯云）