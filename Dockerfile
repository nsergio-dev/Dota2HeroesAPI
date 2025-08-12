FROM gradle:8.10.0-jdk17 AS builder
WORKDIR /app
COPY . .
RUN gradle --no-daemon installDist

FROM eclipse-temurin:17-jre
WORKDIR /app
ENV DB_URL=jdbc:postgresql://db:5432/dota2
ENV DB_USER=dota2
ENV DB_PASSWORD=dota2
ENV JWT_SECRET="my_secret_code"
COPY --from=builder /app/build/install/Dota2HeroesAPI /app/
EXPOSE 8080
CMD ["/app/bin/Dota2HeroesAPI"]