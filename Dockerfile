FROM amazonlinux:2023


WORKDIR /app

RUN dnf update -y \
    && dnf install -y java-17-amazon-corretto \
    && dnf clean all \
    && rm -rf /var/cache/dnf

COPY target/*.jar app.jar

EXPOSE 8085

ENTRYPOINT ["java","-jar","app.jar"]
