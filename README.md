# ProjetosPSP

Repositório com projetos acadêmicos desenvolvidos para o curso de Qualidade de Software.
Cada diretório `PSP0` a `PSP4` contém um exercício diferente em Java, com foco em leitura de arquivos, cálculo estatístico e métricas de software.

## Estrutura do repositório

- `PSP0/` - Análise de métricas de código-fonte: validação de arquivo, contagem de linhas e impressão de resultados.
- `PSP1/` - Contagem de itens e cálculos de LDC para arquivos anotados com marcas `//.i`, `//.m`, `//.b=` e `//.d=`.
- `PSP2/` - Leitura de um conjunto de dados de entrada e cálculo de estatísticas de correlação (`r`).
- `PSP3/` - Cálculo de probabilidade `p` para distribuição `t` de Student com base em `x` e graus de liberdade.
- `PSP4/` - Cálculo inverso de `x` para uma probabilidade `p` e distribuição `t` de Student.

## Como compilar e executar

Cada pasta tem seu próprio programa principal. A forma geral de compilação e execução é:

```bash
cd PSP0
javac *.java
java MainApp
```

```bash
cd PSP1
javac *.java
java _1prg_main
```

```bash
cd PSP2
javac *.java
java _1prg_Main
```

```bash
cd PSP3
javac *.java
java _1prg_Main
```

```bash
cd PSP4
javac *.java
java _1prg_Main
```

> Observação: é necessário ter o JDK instalado. As instruções acima funcionam em qualquer versão moderna do Java (Java 8+).

## Descrição dos módulos

### PSP0
Programa principal: `MainApp.java`

- Solicita o nome do arquivo ao usuário.
- Valida a existência e o conteúdo do arquivo.
- Processa métricas de código via `MetricsProcessor`, `MetricsCollector` e `ResultPrinter`.

### PSP1
Programa principal: `_1prg_main.java`

- Lê o nome do arquivo com código anotado.
- Analisa itens, linhas base, linhas adicionadas, modificadas e deletadas.
- Gera um relatório de métrica de software por classe.

### PSP2
Programa principal: `_1prg_Main.java`

- Lê pares de dados de um arquivo.
- Calcula a correlação `r` usando `_1prg_RCalculator`.
- Apresenta os resultados com `_1prg_RPrinter`.

### PSP3
Programa principal: `_1prg_Main.java`

- Recebe `x` e graus de liberdade do usuário.
- Calcula a probabilidade `p` para a distribuição `t` de Student.
- Imprime o resultado calculado.

### PSP4
Programa principal: `_1prg_Main.java`

- Recebe `p` e graus de liberdade do usuário.
- Encontra o valor `x` que corresponde à probabilidade `p` na distribuição `t`.
- Imprime o valor de `x` encontrado.

## Uso sugerido

- Comece por cada pasta separadamente.
- Garanta que os arquivos de entrada estejam no mesmo diretório ou informe o caminho completo.
- Verifique as mensagens no console para erros de formato ou valores inválidos.

## Observações

- Os nomes de classe usam o padrão do curso, por isso alguns arquivos começam com `_1prg_`.
- Os programas são voltados para aprendizado e análise de métricas/estatística básica.
