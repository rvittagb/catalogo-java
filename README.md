# Catalogo de Filmes e Series

## Nome da aplicacao

Catalogo de Filmes e Series

## Descricao

Sistema CRUD em Java que roda no terminal para cadastrar filmes e series. Os dados ficam so na memoria enquanto o programa esta aberto. O programa ja comeca com 3 registros de exemplo.

Funcionalidades:

- Adicionar filme (titulo, genero, ano, nota, se ja assistiu e duracao)
- Adicionar serie (titulo, genero, ano, nota, se ja assistiu, temporadas e episodios)
- Listar todos os registros
- Buscar por titulo
- Atualizar um registro pelo ID (Enter mantem o valor atual)
- Remover um registro pelo ID, com confirmacao
- O menu continua ate o usuario digitar 0

Validacoes:

- Campos de texto nao podem ficar vazios
- Numeros sao conferidos (nao aceita letras nem valores fora do limite)
- Ano entre 1888 e 2100 e nota entre 0 e 10
- Nao aceita dois registros com o mesmo titulo

Organizacao dos pacotes:

- app: Main.java (menu)
- model: Midia.java (classe abstrata), Filme.java e Serie.java (herdam de Midia)
- service: Catalogo.java (lista e operacoes do CRUD)
- util: Entrada.java (leitura e validacao dos dados)

## Como executar

Precisa ter o JDK instalado.

Pelo terminal, dentro da pasta do projeto:

1. Compilar:

```
javac -d bin src/app/*.java src/model/*.java src/service/*.java src/util/*.java
```

2. Executar:

```
java -cp bin app.Main
```

Pela IDE (IntelliJ, Eclipse ou VS Code): abrir a pasta do projeto, abrir o arquivo src/app/Main.java e rodar.
