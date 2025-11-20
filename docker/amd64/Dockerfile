FROM ubuntu:22.04
# Install toolkit
ENV LANG=en_US.utf8
RUN apt-get update && apt-get install -y locales ca-certificates curl wget java-common openjdk-17-jdk net-tools libyuv-dev libyuv0 cmake make g++ pkg-config doxygen
RUN rm -rf /var/lib/apt/lists/*
RUN localedef -i en_US -c -f UTF-8 -A /usr/share/locale/locale.alias en_US.UTF-8

ENV JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64

WORKDIR /project
