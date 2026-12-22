# Jenkins 中文 Web 界面版

基于 jenkinsci/docker 官方仓库，新增中文界面配置：

- 预装 `locale` 插件
- 预装 `localization-zh-cn` 简体中文插件
- 首次启动自动设置系统语言为 `zh_CN`
- 忽略浏览器语言，强制所有用户使用简体中文
- JVM 默认语言保持英文，避免 Jenkins 启动时缓存部分英文文本

## Linux 服务器 / VPS 部署

SSH 登录服务器后依次执行。

1. 检查 Docker，没装先安装 Docker：

```bash
sudo docker --version && sudo docker compose version
```

2. 拉取仓库。私有仓库会要求登录 GitHub，密码处填 GitHub Token：

```bash
git clone https://github.com/hello-y4/docker-zh.git && cd docker-zh
```

3. 构建并启动：

```bash
sudo docker compose -f compose.zh-cn.yaml up -d --build
```

4. 查看初始管理员密码：

```bash
sudo docker exec jenkins-zh-cn cat /var/jenkins_home/secrets/initialAdminPassword
```

5. 云服务器安全组放行 TCP 8080，浏览器打开并填初始密码解锁：

```text
http://服务器IP:8080
```

## 本机部署

已下载项目时，在项目目录执行：

```bash
docker compose -f compose.zh-cn.yaml up -d --build
```

打开 `http://localhost:8080`，初始管理员密码：

```bash
docker exec jenkins-zh-cn cat /var/jenkins_home/secrets/initialAdminPassword
```

## 只构建镜像

```bash
docker build -f Dockerfile.zh-cn -t jenkins-zh-cn:lts-jdk21 .
docker run -d --name jenkins-zh-cn -p 8080:8080 -p 50000:50000 -v jenkins_home:/var/jenkins_home jenkins-zh-cn:lts-jdk21
```

## 说明

- 部分第三方插件没有简体中文翻译时，仍会显示英文，这是插件本身未汉化。
- 如果使用已有 Jenkins 数据卷，插件和初始化脚本会在容器启动时复制到数据卷；如界面未立即切换，重启一次容器。
