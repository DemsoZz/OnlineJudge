# 基础镜像
FROM openjdk:17-jdk-slim

# 设置时区
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 创建上传目录
RUN mkdir -p /app/uploads && \
    mkdir -p /app/uploads/comment && \
    mkdir -p /app/uploads/avatar
VOLUME /app/uploads

# 安装字体依赖
RUN apt-get update && \
    apt-get install -y --no-install-recommends \
    fontconfig \
    fonts-dejavu \
    libfreetype6 \
    wget \
    && apt-get clean && \
    rm -rf /var/lib/apt/lists/*

RUN mkdir -p /app/fonts
COPY src/main/resources/fonts/simhei.ttf /app/fonts/

# 2. 关键步骤：将自定义字体目录加入系统字体配置，刷新缓存
RUN echo "export FC_FILE_DIR=/app/fonts" >> /etc/profile && \
    fc-cache -fv /app/fonts

# 拷贝jar包
COPY build/libs/KexieOnlineJudge-0.0.1.jar /app.jar

# 入口
ENTRYPOINT ["java","-jar","/app.jar"]





