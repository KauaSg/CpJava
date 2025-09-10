# Projeto Fornecedores

Este projeto é uma aplicação Java que se conecta a um banco de dados Oracle para gerenciar informações de fornecedores e suas ofertas. Para rodar o projeto localmente, siga as instruções abaixo.

## 1. Pré-requisitos

Certifique-se de que você tem o seguinte instalado:

* **Java Development Kit (JDK)**: Versão 8 ou superior.

* **Maven** ou **Gradle** (para gerenciar as dependências, se o projeto usar).

* **IntelliJ IDEA**, **Eclipse** ou outra IDE de sua preferência.

* **Driver JDBC da Oracle**: O arquivo `ojdbc.jar` deve ser adicionado ao classpath do projeto. Se você estiver usando Maven ou Gradle, adicione a dependência correspondente.

## 2. Configuração do Banco de Dados

Antes de executar a aplicação, você deve criar as tabelas necessárias no seu banco de dados Oracle. Conecte-se ao seu banco de dados e execute as seguintes instruções SQL na ordem em que aparecem.

### 2.1. Tabela de Fornecedores
```
-- Tabela FORNECEDOR 
CREATE TABLE FORNECEDOR (
ID        NUMBER PRIMARY KEY,
NOME      VARCHAR2(120) NOT NULL,
CNPJ      VARCHAR2(14) NOT NULL
CONSTRAINT UK_FORNECEDORES_CNPJ UNIQUE
CONSTRAINT CK_FORN_CNPJ CHECK (REGEXP_LIKE(CNPJ, '^[0-9]{14}$')),
EMAIL     VARCHAR2(120),
TELEFONE  VARCHAR2(20),
CATEGORIA VARCHAR2(60),
NOTA      NUMBER(3,1) DEFAULT 0 CONSTRAINT CK_FORN_NOTA CHECK (NOTA BETWEEN 0 AND 10),
ATIVO     NUMBER(1)   DEFAULT 1 CONSTRAINT CK_FORN_ATIVO CHECK (ATIVO IN (0,1))
);

-- Sequência (para PK)
CREATE SEQUENCE SEQ_FORNECEDOR START WITH 1 INCREMENT BY 1 NOCACHE;

-- Trigger para popular ID com a sequence
CREATE OR REPLACE TRIGGER TRG_FORNECEDOR_BI
BEFORE INSERT ON FORNECEDOR
FOR EACH ROW
WHEN (NEW.ID IS NULL)
BEGIN
:NEW.ID := SEQ_FORNECEDOR.NEXTVAL;
END;
```

### 2.2. Tabela de Ofertas
```
CREATE TABLE OFERTAS_FORNECEDOR (
FORNECEDOR_ID NUMBER
CONSTRAINT FK_OFERTAS_FORNECEDOR
REFERENCES FORNECEDOR(ID)
NOT NULL,

CODIGO_ITEM   VARCHAR2(50)
CONSTRAINT NN_CODIGO_ITEM NOT NULL,

PRECO         NUMBER(12,2)
CONSTRAINT CK_OFERTA_PRECO CHECK (PRECO > 0)
NOT NULL,

PRAZO_DIAS    NUMBER(5) DEFAULT 0
CONSTRAINT CK_OFERTA_PRAZO CHECK (PRAZO_DIAS >= 0),

QTD_MINIMA    NUMBER(9) DEFAULT 1
CONSTRAINT CK_OFERTA_QTD CHECK (QTD_MINIMA >= 1),

CONSTRAINT PK_OFERTAS_FORNECEDOR PRIMARY KEY (FORNECEDOR_ID, CODIGO_ITEM)
);
```

## 3. Configuração das Variáveis de Ambiente

O projeto utiliza variáveis de ambiente para a conexão com o banco de dados. Como o projeto usa `System.getenv()`, você precisa configurar as variáveis no ambiente de execução.

### Opção 1: Configuração na IDE (Recomendado)

Você pode adicionar as variáveis de ambiente diretamente na configuração de execução do seu projeto no IntelliJ IDEA (ou outra IDE).

1. Vá em **`Run`** > **`Edit Configurations...`**.

2. Selecione sua classe principal.

3. No campo **`Environment variables`**, adicione as seguintes chaves e valores:

    * `DB_URL`

    * `DB_USER`

    * `DB_SENHA`

### Opção 2: Configuração no Sistema Operacional

Alternativamente, você pode definir as variáveis no seu sistema operacional.

* **Windows**:
```
set DB_URL=jdbc:oracle:thin:@<hostname>:<porta>:<sid>
set DB_USER=<seu_usuario>
set DB_SENHA=<sua_senha>
```
* **macOS / Linux**:
```
export DB_URL="jdbc:oracle:thin:@<hostname>:<porta>:<sid>"
export DB_USER="<seu_usuario>"
export DB_SENHA="<sua_senha>"
```
**Substitua os valores `<hostname>`, `<porta>`, `<sid>`, `<seu_usuario>` e `<sua_senha>`** pelas suas informações de conexão.

## 4. Execução do Projeto

Depois de configurar o banco de dados e as variáveis de ambiente, você pode executar o projeto a partir da sua IDE ou da linha de comando.