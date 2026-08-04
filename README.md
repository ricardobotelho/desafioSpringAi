<h2 align="center">
    Santander 2026 - AI Java Back-end
<br><br>
📝 Spring AI
<h2>

<p align="center">
    <a href="#-introdução">Introdução</a>&nbsp;&nbsp;|&nbsp;&nbsp;
    <a href="#-objetivo">Objetivo</a>&nbsp;&nbsp;|&nbsp;&nbsp;
    <a href="#-tecnologias-utilizadas">Tecnologias Utilizadas</a>&nbsp;&nbsp;|&nbsp;&nbsp;
    <a href="#-conclusão">Conclusão</a>&nbsp;&nbsp;|&nbsp;&nbsp;
</p>
<br>

<br><br>
## 📖 Introdução

A aplicação utiliza **Spring AI** para interpretar comandos enviados pelo usuário em linguagem natural. A partir da solicitação, a Inteligência Artificial identifica a ação desejada e executa automaticamente uma das funcionalidades disponíveis, como cadastrar uma transação financeira ou listar transações por categoria.


<br><br>
## ✨ Objetivo

Sempre que a Inteligência Artificial executa uma Tool, a aplicação registra automaticamente informações importantes no log da aplicação.

As informações registradas são:

* Nome da Tool executada;
* Data e hora da execução;
* Tempo de processamento;
* Status da execução (início, sucesso ou erro);
* Stack Trace em caso de falha.

Essa melhoria torna a aplicação mais observável, facilita a depuração e permite acompanhar o comportamento da IA sem alterar a arquitetura original do projeto.


<br><br>
## 🛠 Tecnologias utilizadas

* Java
* Spring Boot
* Spring AI
* Maven
* SLF4J
* Spring Web
* Docker
* Banco de dados


<br><br>
## ✅ Conclusão

Durante o desenvolvimento deste projeto foi possível compreender diversos conceitos importantes relacionados ao ecossistema Spring e à integração com Inteligência Artificial, como:

* Integração do Spring Boot com Spring AI;
* Utilização do ChatClient para comunicação com modelos de linguagem;
* Uso de Tools (`@Tool`) para execução de funcionalidades da aplicação;
* Organização da aplicação utilizando arquitetura em camadas;
* Criação de APIs REST;
* Boas práticas de logging e observabilidade;
* Evolução incremental de um projeto existente sem modificar sua arquitetura principal.

Esse desafio proporcionou uma visão prática sobre como integrar Inteligência Artificial a aplicações Java modernas utilizando boas práticas de desenvolvimento.


<br><br>
## 🤝 Contribuidores

<a href="https://github.com/ricardobotelho"><img src="https://github.com/ricardobotelho.png" width="45" height="45"></a> &nbsp;