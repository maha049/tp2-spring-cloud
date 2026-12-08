# TP2 — Architecture microservices avec Spring Cloud

Projet Maven multi-modules mettant en œuvre une architecture microservices avec :

- **Eureka** (discovery-service) : annuaire de services
- **Spring Cloud Config** (config-service) : configuration centralisée
- **Spring Cloud Gateway** (gateway-service) : point d'entrée unique
- **customer-service** : gestion des clients
- **account-service** : gestion des comptes bancaires (appel Feign vers customer-service)

## Prérequis

- Java 17
- Maven 3.9+
- Spring Boot 3.1.5 / Spring Cloud 2022.0.4

## Modules et ports

| Module | Port | Rôle |
|---|---|---|
| `discovery-service` | 8761 | Eureka |
| `config-service` | 8889 | Config Server (dépôt local `config-repo/`) |
| `customer-service` | 8084 | Microservice clients |
| `account-service` | 8083 | Microservice comptes |
| `gateway-service` | 9999 | Passerelle |

> Les ports **8889** et **8091** remplacent ceux des énoncés (8888 et 8081), déjà occupés par des conteneurs Docker sur la machine.

## Démarrage

Démarrer les services dans cet ordre :

```bash
java -jar discovery-service/target/discovery-service-0.0.1-SNAPSHOT.jar
java -jar config-service/target/config-service-0.0.1-SNAPSHOT.jar
java -jar customer-service/target/customer-service-0.0.1-SNAPSHOT.jar
java -jar account-service/target/account-service-0.0.1-SNAPSHOT.jar
java -jar gateway-service/target/gateway-service-0.0.1-SNAPSHOT.jar
```

Compilation :

```bash
mvn -DskipTests package
```

## URL utiles

```text
Eureka            http://localhost:8761/
Config Server     http://localhost:8889/customer-service/default

Customer          http://localhost:8084/customers
Customer (id)     http://localhost:8084/customers/1
ConfigTest        http://localhost:8084/configTest
Swagger           http://localhost:8084/swagger-ui.html

Account           http://localhost:8083/api/accounts

Gateway           http://localhost:9999/CUSTOMER-SERVICE/customers
Gateway           http://localhost:9999/CUSTOMER-SERVICE/configTest
Gateway           http://localhost:9999/ACCOUNT-SERVICE/api/accounts
```

Le nom du service dans les URL de la Gateway doit être en **majuscules**.
