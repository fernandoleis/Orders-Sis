# Orders Sis
API REST simples para gerenciar pedidos.

## Requisitos
- Java 17
- Spring Boot
- Docker (opcional)

## Swagger
http://localhost:8080/swagger-ui/index.html

##Actuator
http://localhost:8080/actuator/health

## Executar localmente
./mvnw spring-boot:run

API: http://localhost:8080/orders

Swagger: http://localhost:8080/swagger-ui.html


## Executar com Docker
docker build -t orders-api . docker run -p 8080:8080 Orders-Sis