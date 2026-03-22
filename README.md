# 🚀 Spring Boot gRPC Multi-Module POC

Bem-vindo ao **gRPC Multi-Module POC**! Este projeto é uma Prova de Conceito (Proof of Concept) desenvolvida para demonstrar como construir uma arquitetura moderna, escalável e de alta performance utilizando **Java 21**, **Spring Boot 3**, **gRPC** e **PostgreSQL**.

A arquitetura foi cuidadosamente dividida em múltiplos módulos Maven para garantir total separação de responsabilidades (Decoupling) e máxima reusabilidade do contrato da API.

---

## 🏗️ Arquitetura do Projeto

O projeto adota uma estrutura Maven *multi-module* contendo um "parent POM" e três sub-módulos principais:

- 📦 **`grpc-proto`**: O coração do contrato. Contém os arquivos `.proto` e as configurações do `protobuf-maven-plugin`. Ele é responsável por compilar e gerar as classes utilitárias (Stubs) Java automaticamente baseadas nos proto files. Tanto o cliente quanto o servidor dependem diretamente dele.
- 🖥️ **`grpc-server`**: O servidor backend. Implementa a lógica de negócio, expõe os serviços gRPC definidos no `grpc-proto` localmente e gerencia toda a comunicação e persistência de dados no banco PostgreSQL via `Spring Data JPA`.
- 📱 **`grpc-client`**: Uma aplicação cliente. Exibe como consumir serviços do servidor utilizando os bloqueios e canais configurados do gRPC. Também expõe uma interface padrão REST via `RestController` para simular requisições HTTP comuns acionando a rede gRPC em "background".

---

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3**
- **gRPC & Protocol Buffers** (`grpc-stub`, `grpc-protobuf`)
- **Maven** (com `protobuf-maven-plugin`)
- **PostgreSQL** + **Spring Data JPA / Hibernate**
- **JUnit 5** + **Spring Boot Test**

---

## 📋 Pré-requisitos

Antes de rodar o projeto localmente, certifique-se de ter os seguintes itens na sua máquina:

1. **Java 21** (JDK 21+) configurado no seu `PATH`;
2. **Apache Maven 3.8+** instalado;
3. Um servidor ou contêiner local de **PostgreSQL** rodando;
4. IDE a sua escolha (Ex: VS Code com a extensão *Extension Pack for Java* ou IntelliJ IDEA).

---

## ⚙️ Configurações (Atenção!)

Para que o módulo **`grpc-server`** consiga conectar-se ao banco de dados com segurança, o projeto utiliza variáveis de ambiente injetadas em seu `application.yaml`.

Na raiz do projeto, crie um arquivo chamado **`.env`** com as credenciais do seu banco de dados local:

```env
DB_SERVER=localhost:5432
DB_NAME=seu_banco_aqui
DB_USER=postgres
DB_PASSWORD=sua_senha_aqui
```

> ⚠️ **Atenção:** O arquivo `.env` já foi colocado no `.gitignore` para a sua segurança, portanto, sinta-se à vontade para configurá-lo.

---

## 🚀 Como Executar

### 1. Compilar o Contrato gRPC (Stubs)
Na raiz do workspace, rode um _clean install_ para compilar os stubs do `grpc-proto` corretamente antes de rodar os outros módulos:
```bash
mvn clean install -DskipTests
```

### 2. Rodar o Servidor (`grpc-server`)
Com as dependências supridas e seu banco rodando, acione o seu servidor através do Maven (ou inicie diretamente `GrpcServerPocApplication.java` pela IDE validando o `.env`):
```bash
mvn spring-boot:run -pl grpc-server
```
*(O banco irá atualizar a estrutura automaticamente e o servidor gRPC ouvirá requisições).*

### 3. Rodar o Cliente (`grpc-client`)
Após o servidor ter iniciado, em um terminal separado inicie a simulação do cliente REST:
```bash
mvn spring-boot:run -pl grpc-client
```

---

## 🧪 Testando as Requisições

Com o Servidor e o Cliente no ar, você pode acionar a sua chamada REST no client, que irá por sua vez invocar o gRPC no backend! 
Faça uma chamada `GET` simples no seu browser ou Insomnia/Postman:

```http
GET http://localhost:8080/hello?name=Visitante
```

*(Lembre-se de certificar-se da porta onde a aplicação REST do cliente subiu, o padrão interno do Spring normalmente é 8080 caso não seja configurado em outro formato no `application.yaml` do client).*

---

### 📝 Licença

Desenvolvido para fins de aprendizado e estruturação (Proof of Concept). Sinta-se à vontade para utilizar o formato e estrutura como boilerplate para aplicações microsserviços do mundo real!
