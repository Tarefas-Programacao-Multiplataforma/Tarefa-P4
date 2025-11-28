# Demonstração de Mensageria com Kafka e Spring Boot

Este projeto é uma demonstração prática de uma arquitetura de microsserviços orientada a eventos utilizando **Apache Kafka** e **Spring Boot**. O sistema simula um fluxo de produção e consumo de mensagens em um ambiente containerizado.

## 📋 Visão Geral

O projeto é composto por um cluster Kafka, um serviço produtor que expõe uma API REST e dois serviços consumidores que processam as mensagens. O objetivo é demonstrar como configurar tópicos, produtores e consumidores, além de ilustrar o comportamento de grupos de consumidores (Consumer Groups).

### Componentes da Arquitetura

*   **Zookeeper**: Gerenciador de coordenação para o cluster Kafka.
*   **Kafka Cluster**: Composto por 3 brokers (`kafka1`, `kafka2`, `kafka3`) para garantir alta disponibilidade e replicação.
*   **Producer Service**: Aplicação Spring Boot que recebe requisições HTTP e publica mensagens no tópico `mensagem.publicada`.
*   **Consumer Services**: Duas instâncias da aplicação consumidora (`consumer1` e `consumer2`), configuradas em grupos de consumidores distintos (`consumer-group-1` e `consumer-group-2`). Isso significa que ambas receberão uma cópia de cada mensagem publicada (modelo Pub/Sub).

## 🚀 Como Executar

### Pré-requisitos

*   Docker
*   Docker Compose

### Passo a Passo

1.  Navegue até a pasta raiz do projeto (onde está o arquivo `docker-compose.yml`).
2.  Inicie os containers com o comando:

    ```bash
    docker-compose up --build
    ```

    Aguarde até que todos os serviços (Zookeeper, Kafkas, Producer e Consumers) estejam saudáveis e rodando.

## 🧪 Como Testar

### 1. Enviar uma Mensagem

O serviço **Producer** expõe um endpoint REST na porta `8080`. Você pode enviar uma mensagem utilizando o `curl` ou qualquer cliente HTTP (como Postman).

**Exemplo com cURL:**

```bash
curl -X POST http://localhost:8080/mensagens \
  -H "Content-Type: text/plain" \
  -d "Olá, Kafka!"
```

### 2. Verificar o Consumo

Como os consumidores estão em grupos diferentes, ambos devem processar a mensagem enviada. Verifique os logs dos containers `consumer1` e `consumer2` para confirmar o recebimento.

Em outro terminal, você pode acompanhar os logs:

```bash
# Logs do Consumer 1
docker-compose logs -f consumer1

# Logs do Consumer 2
docker-compose logs -f consumer2
```

Você deverá ver a mensagem "Olá, Kafka!" sendo processada em ambos os logs.

## ⚙️ Configurações Principais

*   **Tópico Kafka**: `mensagem.publicada`
*   **Porta da API (Producer)**: `8080`
*   **Brokers Kafka**: Portas externas `9092`, `9093`, `9094` (acessíveis via localhost).
