# spring-cloud-gateway-demo

- ## 开启访问日志
    * Add VM options: ` -Dreactor.netty.http.server.accessLogEnabled=true `
    * Program arguments: ` --spring.config.additional-location=file:${user.dir}\conf\ --logging.config=${user.dir}\conf\logback-spring.xml `