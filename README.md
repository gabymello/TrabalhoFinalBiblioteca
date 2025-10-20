📚 Sobre o projeto
O Sistema de Gerenciamento de Biblioteca tem como objetivo organizar o controle de livros, usuários, empréstimos e clientes.
Ele permite cadastrar, listar, atualizar e excluir informações do banco de dados de forma prática e segura, utilizando a integração entre Java e MySQL.

O projeto foi desenvolvido com base na arquitetura em camadas (MVC), separando bem as responsabilidades de cada parte:
	•	DTO (Data Transfer Object) → responsável por armazenar e transportar os dados.
	•	DAO (Data Access Object) → responsável pela comunicação com o banco de dados.
	•	VIEW → responsável pela interface gráfica (telas do sistema).

⚙ Funcionalidades
	•	📘 Gerenciamento de Livros: cadastro, atualização, exclusão e listagem de livros.
	•	👤 Gerenciamento de Clientes: registro e edição de informações de leitores.
	•	🔄 Controle de Empréstimos: registrar, consultar e encerrar empréstimos.
	•	🔍 Consultas: pesquisa de livros disponíveis e empréstimos ativos.

🗄 Banco de Dados
O sistema utiliza o MySQL como banco de dados, com tabelas para livros, clientes e empréstimos, conectadas por chaves estrangeiras.
A conexão é feita pela classe ConexaoDAO, que usa o JDBC para estabelecer o vínculo entre o Java e o MySQL.

🚀 Como Executar o Projeto
	1.	Clone o repositório ou importe o projeto no NetBeans.
	2.	Crie o banco de dados no MySQL executando o script SQL fornecido.
	3.	Ajuste o usuário e a senha do banco na classe ConexaoDAO.
	4.	Compile e execute o projeto a partir da classe principal (TelaPrincipal.java).
	5.	Use as telas de cadastro para testar o sistema.

	📜 Exemplo 
	CREATE TABLE clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(100),
    endereco VARCHAR(150)
);

👩‍💻 Desenvolvedoras
Flávia da Silva de Oliveira – responsável pela criação do banco de dados MySQL, desenvolvimento da interface gráfica (VIEW), organização da estrutura do projeto e integração inicial com o banco de dados.

Gabriely Mello – responsável pela implementação das classes DAO e DTO, complementação e aperfeiçoamento do banco de dados, além do desenvolvimento dos códigos internos da View, como as funcionalidades dos botões e a comunicação com o DAO.

Juntas, realizamos a organização final do sistema, testes completos das funcionalidades e a implementação do CRUD (Create, Read, Update e Delete), garantindo o correto funcionamento entre as camadas do projeto.
