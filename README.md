# Spring Cloud Demo

## Introduction
This project is a basic Spring cloud demo aimed at quickly getting started with Spring Cloud. At the same time, some adjustments have been made for the new versions of Spring Cloud and Spring Boot to make the project run smoothly.
Under normal circumstances, all modules can run (note: some configurations need to be modified to your own, such as database connections, versions of certain applications you downloaded)

## Version Selection
- Spring Cloud: 2025.1.0
- Spring Cloud Alibaba: 2025.1.0.0
- Spring Boot: 4.0.0

- Consul: 1.22.6
- Nacos Console: 3.2.0
- Seata: 2.6.0
- Sentinel Dashboard: 1.8.9

## Precautions
- If Seata chooses Nacos as the configuration center and your Nacos Console version is higher (such as 3.2.0), running Seata Server should encounter an error because some Nacos APIs used by Seata have been removed or split in the new Nacos version. Therefore, you need to download a [jar](https://github.com/nacos-group/nacos-api-legacy-adapter/releases/tag/3.2.0.2) and place it in the plugins directory of Nacos to support API calls in the old version
