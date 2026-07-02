# Algoritmo de Levenshtein

## 📌 Sobre o Projeto

Este projeto implementa o **Algoritmo de Levenshtein** em **Java**, utilizando programação estruturada para calcular a distância entre duas palavras ou textos.

O algoritmo determina a quantidade mínima de operações necessárias para transformar uma palavra em outra.

As operações permitidas são:

* Inserção de um caractere;
* Remoção de um caractere;
* Substituição de um caractere.

---

## 🎯 Objetivo

O objetivo deste projeto é demonstrar como funciona o algoritmo de Levenshtein utilizando uma matriz de comparação, permitindo visualizar passo a passo o cálculo da distância entre duas palavras.

Além disso, o projeto busca reforçar conceitos importantes de:

* Matrizes bidimensionais;
* Estruturas de repetição;
* Condicionais;
* Manipulação de Strings;
* Programação em Java.

---

## ⚙️ Como o algoritmo funciona

O algoritmo compara duas palavras caractere por caractere.

Inicialmente é criada uma matriz com:

* número de linhas = tamanho da primeira palavra + 1;
* número de colunas = tamanho da segunda palavra + 1.

A primeira linha e a primeira coluna são preenchidas com valores sequenciais, representando o custo para transformar uma palavra vazia na outra apenas por inserções ou remoções.

Depois, cada posição da matriz é preenchida comparando os caracteres das duas palavras.

### Se os caracteres forem iguais

O custo é **0**.

O algoritmo copia o valor da diagonal superior esquerda.

Exemplo:

```
Casa
Casa
```

Comparando:

```
C == C
```

Nenhuma operação é necessária.

---

### Se os caracteres forem diferentes

O algoritmo calcula três possibilidades:

* Inserção
* Remoção
* Substituição

Escolhe o menor valor entre elas e soma 1.

Exemplo:

```
Casa
Cama
```

Comparando:

```
s ≠ m
```

Será escolhido o menor custo entre as três operações.

---

## 📊 Exemplo de Matriz

Comparando:

```
Casa
Cama
```

A matriz é preenchida gradativamente até chegar ao resultado final.

Exemplo simplificado:

```
    C A M A
  0 1 2 3 4
C 1 0 1 2 3
A 2 1 0 1 2
S 3 2 1 1 2
A 4 3 2 2 1
```

O último elemento da matriz representa a **Distância de Levenshtein**.

Neste caso:

```
Distância = 1
```

Ou seja, apenas uma substituição transforma **Casa** em **Cama**.

---

## 💻 Tecnologias Utilizadas

* Java
* Visual Studio Code
* Scanner (entrada de dados)
* Matrizes
* Estruturas de repetição (`for`)
* Estruturas condicionais (`if`)

---

## ▶️ Como Executar

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

2. Abra o projeto no Visual Studio Code.

3. Compile o arquivo Java.

4. Execute o programa.

5. Digite as duas palavras que deseja comparar.

Exemplo:

```
Primeira palavra:
Casa

Segunda palavra:
Cama
```

Saída:

```
Distância de Levenshtein: 1
```

---

## 📚 Aplicações do Algoritmo

O algoritmo de Levenshtein é amplamente utilizado em diversas áreas da computação, como:

* Corretores ortográficos;
* Sugestão de palavras;
* Busca aproximada em bancos de dados;
* Sistemas de recomendação;
* Comparação de textos;
* Bioinformática (comparação de sequências de DNA).

---

## ✅ Conclusão

O algoritmo de Levenshtein é uma técnica eficiente para medir a semelhança entre duas palavras.

Sua implementação permite compreender diversos conceitos fundamentais da programação, como manipulação de matrizes, comparação de caracteres e resolução de problemas por programação dinâmica.

Além de seu valor acadêmico, é um algoritmo bastante utilizado em aplicações reais, tornando seu estudo importante para quem está aprendendo estruturas de dados e desenvolvimento de software.

---

## 👨‍💻 Desenvolvido por

Projeto desenvolvido como atividade acadêmica no curso de Desenvolvimento de Sistemas, com o objetivo de compreender e implementar o algoritmo de Levenshtein em Java.
