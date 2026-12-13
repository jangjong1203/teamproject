
# 1단계: Gradle 빌드
FROM eclipse-temurin:17-jdk AS builder

WORKDIR /app

# Gradle 설정 파일 복사
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle settings.gradle ./

# 소스 코드 복사
COPY src ./src

# Gradle Wrapper 실행 권한 부여
RUN chmod +x gradlew

# Spring Boot 실행 파일 생성
RUN ./gradlew clean bootJar -x test --no-daemon


# 2단계: 실행 환경
FROM eclipse-temurin:17-jre

WORKDIR /app

# 빌드된 JAR 복사
COPY --from=builder /app/build/libs/*.jar app.jar

# Render 기본 포트
EXPOSE 10000

# 서버 실행
ENTRYPOINT ["sh", "-c", "java -Dserver.address=0.0.0.0 -Dserver.port=${PORT:-10000} -jar app.jar"]
