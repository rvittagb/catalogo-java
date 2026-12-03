# Catalogo de Filmes e Series

## Nome da aplicacao

Catalogo de Filmes e Series (versao 2, com interface grafica e arquivo)

## Descricao das funcionalidades

Sistema CRUD em Java para cadastrar filmes e series. E a continuacao do trabalho anterior, que rodava no terminal e guardava os dados so na memoria. Agora o programa tem uma janela feita com Swing e os dados ficam salvos no arquivo dados/catalogo.csv, entao continuam la quando o programa e fechado e aberto de novo.

Funcionalidades:

- Adicionar: preencher o formulario e clicar em Adicionar. O ID e gerado sozinho.
- Listar: os registros aparecem na tabela com ID, tipo, titulo, genero, ano, nota, se ja foi assistido e os detalhes (duracao do filme ou temporadas e episodios da serie).
- Atualizar: clicar numa linha da tabela, os dados vao para o formulario. Depois e so alterar e clicar em Atualizar.
- Remover: clicar numa linha e depois em Remover. O programa pede confirmacao.
- Buscar por titulo: digitar parte do titulo e clicar em Buscar (ou apertar Enter). O botao Mostrar todos volta a lista completa.
- Limpar campos: limpa o formulario para cadastrar um registro novo.

Componentes da janela:

- Caixas de texto para titulo, ano, nota, duracao, temporadas, episodios e busca
- Dropdown para o tipo (Filme ou Serie) e para o genero
- Checkbox para marcar se ja assistiu
- Botoes para adicionar, atualizar, remover e limpar
- Tabela com os registros

Se o tipo for Filme so o campo de duracao fica liberado. Se for Serie so temporadas e episodios.

Validacoes:

- Titulo obrigatorio e nao pode repetir
- Ano precisa ser numero inteiro entre 1888 e 2100
- Nota entre 0 e 10 (aceita 8.5 ou 8,5)
- Duracao entre 1 e 1000 minutos
- Temporadas entre 1 e 100 e episodios nao pode ser menor que temporadas
- O titulo nao pode ter ponto e virgula porque ele e o separador do arquivo
- Se algum campo estiver errado aparece uma mensagem e nada e salvo

Persistencia:

O arquivo dados/catalogo.csv e salvo toda vez que um registro e adicionado, atualizado ou removido, e e lido quando o programa abre. Se o arquivo ainda nao existir ele e criado com 3 registros de exemplo. Linhas com formato errado no arquivo sao ignoradas.

Exemplo do arquivo:

```
tipo;id;titulo;genero;ano;nota;assistido;duracao;temporadas;episodios
Filme;1;Interestelar;Ficcao;2014;9.5;true;169;0;0
Serie;3;Breaking Bad;Drama;2008;9.8;false;0;5;62
```

Requisitos do trabalho e onde estao no codigo:

- Estruturas condicionais: validacoes (Validacao.java), escolha entre Filme e Serie (JanelaPrincipal.java e ArquivoCSV.java)
- Lacos de repeticao: busca e atualizacao na lista (Catalogo.java), leitura e gravacao das linhas do arquivo (ArquivoCSV.java), montagem da tabela (JanelaPrincipal.java)
- Funcoes: cada acao da tela e um metodo separado (adicionar, atualizar, remover, buscar, lerFormulario, limparFormulario)
- Orientacao a objetos: classes com atributos privados, getters e setters, heranca (Filme e Serie herdam de Midia) e polimorfismo (getTipo e getDetalhes)
- Interface grafica: JFrame com caixas de texto, dropdowns, checkbox, botoes e tabela
- Persistencia de dados: arquivo csv em dados/catalogo.csv

Organizacao dos pacotes:

- app: Main.java (inicia o programa e abre a janela)
- model: Midia.java (classe abstrata), Filme.java e Serie.java (herdam de Midia)
- service: Catalogo.java (lista de registros e operacoes do CRUD)
- dados: ArquivoCSV.java (le e grava o arquivo csv)
- gui: JanelaPrincipal.java (janela com formulario, botoes e tabela)
- util: Validacao.java (validacao dos campos)

## Como executar o projeto

Precisa ter o JDK instalado (versao 8 ou mais nova).

Pelo terminal, dentro da pasta do projeto:

1. Compilar:

```
javac -d bin src/app/*.java src/model/*.java src/service/*.java src/dados/*.java src/gui/*.java src/util/*.java
```

2. Executar:

```
java -cp bin app.Main
```

Pela IDE (IntelliJ, Eclipse ou VS Code): abrir a pasta do projeto, abrir o arquivo src/app/Main.java e rodar. Se a IDE pedir, marcar a pasta src como pasta de codigo fonte.

O arquivo csv fica na pasta dados dentro da pasta onde o programa e executado.
