# Demo flagd feature flags application 

Spring boot example for using feature flags with flagd and external settings service.

Run application with docker compose
```
gradle clean build
docker-compose up --build
```



Docker run images:
## flagd 
Official image flagd provider 

## flag-manager-service
manager service with settings for flagd. Contains rest endpoins for get and change flag values.
[Swagger](http://localhost:8180/swagger-ui/index.html)

## backend-service 
Simple backend service for using feature flags
[Swagger](http://localhost:8280/swagger-ui/index.html)
