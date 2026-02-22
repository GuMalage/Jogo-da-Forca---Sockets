# 🎮 Jogo da Forca TCP — Cliente/Servidor em Java

Implementação de um **Jogo da Forca em rede**, utilizando **Sockets TCP** em Java com arquitetura **Cliente/Servidor**.

O servidor controla a lógica do jogo e o cliente interage via terminal.

---

## 📌 Sobre o Projeto

O sistema é composto por:

* 🖥 **Servidor (`TcpServer`)**

  * Define a palavra secreta (manual ou aleatória)
  * Controla tentativas
  * Processa chutes (letra ou palavra)
  * Envia status do jogo ao cliente

* 💻 **Cliente (`TcpClient`)**

  * Conecta ao servidor via TCP
  * Exibe o estado do jogo
  * Envia os chutes do jogador

Comunicação realizada através de:

* `ServerSocket`
* `Socket`
* `BufferedReader`
* `PrintWriter`

---

## 🧠 Conceitos Aplicados

* Programação em rede (TCP/IP)
* Arquitetura Cliente/Servidor
* Manipulação de Streams
* Estruturas de dados (`Set`)
* Controle de estado de jogo
* Tratamento de exceções
* Try-with-resources

---

## 🎮 Regras do Jogo

* O jogador possui **6 tentativas**.
* Pode digitar:

  * Uma **letra**
  * A **palavra completa**
  * `!` ou `sair` para encerrar
* O jogo termina quando:

  * ✔ A palavra é descoberta
  * ❌ As tentativas acabam
  * 🚪 O jogador encerra

---

## 📂 Estrutura do Projeto

```bash
org.example
│
├── Main.java        # Inicialização (cliente ou servidor)
├── TcpServer.java   # Lógica do servidor
└── TcpClient.java   # Cliente TCP
```

---

## ⚙️ Como Executar

### 1️⃣ Compilar

```bash
javac org/example/*.java
```

---

### 2️⃣ Executar o Servidor

```bash
java org.example.Main
```

(O servidor aguardará conexão na porta 5000)

---

### 3️⃣ Executar o Cliente

Em outro terminal:

```bash
java org.example.Main
```

⚠ Ajuste o IP no cliente se necessário:

```java
new TcpClient("172.30.12.6", 5000);
```

Para rodar localmente:

```java
new TcpClient("localhost", 5000);
```

---

## 🔄 Fluxo de Comunicação

1. Servidor inicia e define a palavra.
2. Cliente conecta.
3. Servidor envia status do jogo.
4. Cliente envia chute.
5. Servidor processa e responde.
6. Quando o jogo termina, o servidor envia mensagem iniciada com `FIM:`.

---

## 🎯 Objetivo Acadêmico

Projeto desenvolvido para prática de:

* Projeto da Matéria de Aplicações Distribuidas e Concorrentes
* Comunicação TCP
* Programação concorrente básica
* Arquitetura distribuída simples
