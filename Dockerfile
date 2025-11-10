FROM openjdk:21-jdk

ADD build/libs/springboot-cassandra-docker-0.0.1-SNAPSHOT.jar springboot-cassandra-docker-0.0.1-SNAPSHOT.jar

ENTRYPOINT [ "java", "-jar", "springboot-cassandra-docker-0.0.1-SNAPSHOT.jar" ]