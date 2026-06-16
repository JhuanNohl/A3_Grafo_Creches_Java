# Avaliacao A3 - Grafo de Creches em Java

Projeto desenvolvido para a unidade curricular **Estrutura de Dados e Analise de Algoritmos**.

O objetivo e representar um subconjunto de creches de uma cidade e suas conexoes, medidas em quilometros, utilizando estruturas de dados em Java.

## Funcionalidades implementadas

- Ler os dados do grafo a partir de um arquivo `.txt`.
- Informar o numero de conexoes possiveis partindo de cada creche.
- Listar, para uma dada creche, as creches conectadas em ordem crescente de distancia.
- Informar a distancia entre duas creches, quando existir conexao direta.
- Incluir novas conexoes entre creches.
- Exibir a matriz estatica de adjacencia com valores 0 e 1.

## Estruturas de dados utilizadas

- **Matriz estatica de adjacencia (`int[][]`)**: armazena a existencia de conexao entre duas creches, usando 0 para ausencia e 1 para existencia.
- **Lista simplesmente encadeada**: armazena as conexoes e as distancias entre as creches, sem uso de estruturas nativas como `ArrayList`, `LinkedList`, `HashMap` ou similares.
- **Vetor de nomes (`String[]`)**: usado para indexar as creches na matriz estatica.

## Organizacao dos arquivos

```text
A3_Grafo_Creches_Java/
├── README.md
├── grafo_creches.txt
└── src/
    └── Main.java
```

## Formato do arquivo de entrada

O arquivo `grafo_creches.txt` usa duas secoes:

```text
CRECHES
NomeDaCreche
OutraCreche

CONEXOES
CrecheA;CrecheB;distancia
```

Exemplo:

```text
JoanaTimoteo;AmaroCavalcante;2.9
```

Isso representa uma conexao de 2,9 km entre as creches JoanaTimoteo e AmaroCavalcante.

## Como executar o projeto localmente

### 1. Instalar o Java

Verifique se o Java esta instalado:

```bash
java -version
javac -version
```

Caso nao esteja instalado, instale o JDK 17 ou superior.

### 2. Compilar o projeto

No terminal, entre na pasta do projeto:

```bash
cd A3_Grafo_Creches_Java
```

Compile o arquivo Java:

```bash
javac src/Main.java
```

### 3. Executar o programa

Execute informando o arquivo de entrada:

```bash
java -cp src Main grafo_creches.txt
```

Tambem e possivel executar sem parametro, desde que o arquivo `grafo_creches.txt` esteja na mesma pasta em que o comando for executado:

```bash
java -cp src Main
```

## Menu do sistema

Ao executar o programa, sera exibido o menu:

```text
1 - Listar creches cadastradas
2 - Informar numero de conexoes partindo de cada creche
3 - Listar conexoes de uma creche em ordem crescente de distancia
4 - Informar distancia entre duas creches
5 - Incluir nova conexao entre creches
6 - Exibir matriz estatica de adjacencia
0 - Sair
```

## Passos para publicar no GitHub

### Opcao A - Publicar pelo site do GitHub

1. Acesse sua conta no GitHub.
2. Clique em **New repository**.
3. Defina um nome para o repositorio, por exemplo:

```text
A3_Grafo_Creches_Java
```

4. Escolha a visibilidade como **Public** ou **Private**, conforme orientacao do professor.
5. Clique em **Create repository**.
6. No seu computador, abra a pasta do projeto.
7. Envie os arquivos `README.md`, `grafo_creches.txt` e a pasta `src` pelo botao **Add file > Upload files**.
8. Clique em **Commit changes**.
9. Copie o link do repositorio e envie no Ulife.

### Opcao B - Publicar usando Git pelo terminal

1. Entre na pasta do projeto:

```bash
cd A3_Grafo_Creches_Java
```

2. Inicialize o repositorio Git:

```bash
git init
```

3. Adicione os arquivos:

```bash
git add .
```

4. Crie o primeiro commit:

```bash
git commit -m "Entrega A3 - Grafo de Creches em Java"
```

5. Crie um repositorio vazio no GitHub com o nome `A3_Grafo_Creches_Java`.

6. Conecte a pasta local ao repositorio remoto, substituindo `SEU_USUARIO` pelo seu usuario do GitHub:

```bash
git remote add origin https://github.com/SEU_USUARIO/A3_Grafo_Creches_Java.git
```

7. Renomeie a branch principal para `main`:

```bash
git branch -M main
```

8. Envie os arquivos para o GitHub:

```bash
git push -u origin main
```

9. Abra o repositorio no navegador, copie o link e envie no Ulife.

## Observacoes importantes

- O grafo foi tratado como nao direcionado, pois as conexoes entre creches representam vias ou rotas possiveis entre dois pontos.
- Ao incluir uma nova conexao, a matriz de adjacencia e atualizada nos dois sentidos.
- Caso a conexao ja exista, a distancia cadastrada e atualizada.
- O codigo evita o uso de colecoes nativas de Java para armazenar as conexoes.
