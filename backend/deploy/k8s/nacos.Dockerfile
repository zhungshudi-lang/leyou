FROM eclipse-temurin:8-jre

WORKDIR /home/nacos

COPY target/nacos-server.jar target/nacos-server.jar
COPY conf conf

EXPOSE 8848

ENTRYPOINT ["sh", "-c", "java -Xms512m -Xmx512m -Dnacos.standalone=true -Dloader.path=/home/nacos/plugins/health,/home/nacos/plugins/cmdb,/home/nacos/plugins/mysql -Dnacos.home=/home/nacos -jar /home/nacos/target/nacos-server.jar --spring.config.location=classpath:/,classpath:/config/,file:./,file:./config/,file:/home/nacos/conf/ --logging.config=/home/nacos/conf/nacos-logback.xml --server.max-http-header-size=524288"]
