FROM eclipse-temurin:21-jdk

RUN apt-get update && apt-get install -y \
    xvfb \
    mysql-client \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY src/ ./src/
COPY bin/ ./bin/

RUN javac --module-source-path src -d out $(find src -name "*.java")

EXPOSE 3306

CMD ["sh", "-c", "Xvfb :99 -screen 0 1024x768x16 & sleep 2 && java --module-path out -m Gestion_Inscriptions_Universite/main.main"]
