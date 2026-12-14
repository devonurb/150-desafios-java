# ☕ 150 Projetos Práticos com Java

> Um projeto por dia, durante 150 dias: da primeira linha de código a sistemas completos, usando só Java e poucas bibliotecas essenciais, sem frameworks.

![Java](https://img.shields.io/badge/Java-21%2B-E76F00?style=for-the-badge&logo=openjdk&logoColor=white)
![Progresso](https://img.shields.io/badge/progresso-0%2F150-1E2B3A?style=for-the-badge)
![Status](https://img.shields.io/badge/status-em%20andamento-5382A1?style=for-the-badge)

---

## 📌 Sobre o desafio

Este repositório registra minha jornada no desafio **150 Projetos Práticos com Java**. A regra é simples: **um projeto por dia**, seguindo uma trilha progressiva de 10 módulos.

O objetivo não é só aprender a sintaxe, e sim construir repertório resolvendo problemas reais. Os temas vão de lógica e orientação a objetos até concorrência, redes, padrões de projeto e sistemas completos, como um banco de dados chave-valor, um interpretador e um emulador.

**Início:** DD/MM/AAAA
**Previsão de término:** DD/MM/AAAA

---

## 🗺️ Mapa da jornada

| Fase | Dias | Foco |
|---|---|---|
| 🧱 Base sólida | 1 a 30 | Sintaxe, lógica de programação e orientação a objetos |
| 🧰 Ferramentas da linguagem | 31 a 60 | Coleções, generics, exceções, arquivos e I/O |
| 🧠 Pensamento de engenheiro | 61 a 90 | Java moderno, programação funcional, algoritmos e estruturas de dados |
| 🌐 Mundo real | 91 a 120 | Concorrência, banco de dados, redes, interfaces gráficas e reflection |
| 🚀 Profissional | 121 a 150 | Testes, padrões de projeto, arquitetura, desempenho e portfólio |

---

## 📊 Progresso por módulo

| Módulo | Tema | Dias | Nível | Concluídos |
|---|---|---|---|---|
| 01 | Fundamentos da Linguagem | 001 a 015 | Iniciante | 0/15 |
| 02 | Programação Orientada a Objetos | 016 a 030 | Iniciante / Intermediário | 0/15 |
| 03 | Coleções e Generics | 031 a 045 | Intermediário | 0/15 |
| 04 | Exceções, Arquivos e I/O | 046 a 060 | Intermediário | 0/15 |
| 05 | Java Moderno e Programação Funcional | 061 a 075 | Intermediário | 0/15 |
| 06 | Algoritmos e Estruturas de Dados | 076 a 090 | Intermediário / Avançado | 0/15 |
| 07 | Concorrência e Paralelismo | 091 a 105 | Avançado | 0/15 |
| 08 | Banco de Dados, Redes e Interfaces | 106 a 120 | Avançado | 0/15 |
| 09 | Engenharia de Software: Ferramentas, Testes e Padrões | 121 a 135 | Avançado | 0/15 |
| 10 | Projetos Integradores de Portfólio | 136 a 150 | Avançado / Sênior | 0/15 |
| | **Total** | | | **0/150** |

---

## 🛠️ Tecnologias

- **Linguagem:** Java 21 ou 25 (LTS)
- **Build:** linha de comando (`javac` e `java`) nos primeiros módulos; Maven a partir do módulo 8
- **Testes:** JUnit 5, AssertJ e Mockito
- **Banco de dados:** H2, SQLite e PostgreSQL
- **Interfaces gráficas:** Swing e JavaFX
- **Ferramentas:** Git, IntelliJ IDEA ou VS Code, JMH, Java Flight Recorder

---

## 📁 Estrutura do repositório

```
150-projetos-java/
├── modulo-01-fundamentos/
│   ├── dia-001/
│   │   ├── src/
│   │   └── README.md
│   ├── dia-002/
│   └── ...
├── modulo-02-orientacao-a-objetos/
├── modulo-03-colecoes-e-generics/
├── modulo-04-excecoes-arquivos-io/
├── modulo-05-java-moderno/
├── modulo-06-algoritmos/
├── modulo-07-concorrencia/
├── modulo-08-banco-redes-interfaces/
├── modulo-09-engenharia-de-software/
├── modulo-10-projetos-integradores/
└── README.md
```

Cada pasta de dia tem o próprio `README.md`, que diz o que o projeto faz, como rodar e o que aprendi.

---

## ▶️ Como executar

**Projetos sem dependências (módulos 1 a 7):**

```bash
cd modulo-01-fundamentos/dia-001
java src/Main.java
```

> A partir do Java 11, um arquivo único roda direto com `java Arquivo.java`, sem compilar antes. Com vários arquivos:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

**Projetos com Maven (módulos 8 a 10):**

```bash
mvn clean package
java -jar target/nome-do-projeto.jar
```

**Testes:**

```bash
mvn test
```

---

## ✅ Definição de pronto

Um dia só é marcado como concluído quando:

- [ ] Todos os requisitos do projeto funcionam e foram testados
- [ ] O código está neste repositório com commits descritivos
- [ ] O README do projeto explica objetivo, tecnologias, como rodar e aprendizados
- [ ] Não há senhas, chaves ou credenciais no código
- [ ] *(Opcional)* O desafio extra foi feito

---

## 📅 Lista completa dos projetos

> Legenda: ⬜ pendente · 🔄 em andamento · ✅ concluído · ⭐ desafio extra feito

### Módulo 01 · Fundamentos da Linguagem

| Dia | Projeto | Status |
|---|---|---|
| 001 | [Olá, Java](modulo-01-fundamentos/dia-001) | ⬜ |
| 002 | [Calculadora de IMC](modulo-01-fundamentos/dia-002) | ⬜ |
| 003 | [Conversor de Unidades com Menu](modulo-01-fundamentos/dia-003) | ⬜ |
| 004 | [Tabuada e Par ou Ímpar](modulo-01-fundamentos/dia-004) | ⬜ |
| 005 | [Jogo de Adivinhação](modulo-01-fundamentos/dia-005) | ⬜ |
| 006 | [Média Escolar com Arrays](modulo-01-fundamentos/dia-006) | ⬜ |
| 007 | [Verificador de Palíndromos](modulo-01-fundamentos/dia-007) | ⬜ |
| 008 | [Analisador de Texto](modulo-01-fundamentos/dia-008) | ⬜ |
| 009 | [Números Primos](modulo-01-fundamentos/dia-009) | ⬜ |
| 010 | [Sequência de Fibonacci](modulo-01-fundamentos/dia-010) | ⬜ |
| 011 | [Caixa Eletrônico](modulo-01-fundamentos/dia-011) | ⬜ |
| 012 | [Jogo da Velha no Console](modulo-01-fundamentos/dia-012) | ⬜ |
| 013 | [Conversor de Bases Numéricas](modulo-01-fundamentos/dia-013) | ⬜ |
| 014 | [Calendário do Mês](modulo-01-fundamentos/dia-014) | ⬜ |
| 015 | [Mini Projeto: Controle de Gastos](modulo-01-fundamentos/dia-015) | ⬜ |

### Módulo 02 · Programação Orientada a Objetos

| Dia | Projeto | Status |
|---|---|---|
| 016 | [Conta Bancária](modulo-02-orientacao-a-objetos/dia-016) | ⬜ |
| 017 | [Cadastro de Produtos](modulo-02-orientacao-a-objetos/dia-017) | ⬜ |
| 018 | [Funcionários com Herança](modulo-02-orientacao-a-objetos/dia-018) | ⬜ |
| 019 | [Formas Geométricas](modulo-02-orientacao-a-objetos/dia-019) | ⬜ |
| 020 | [Sistema de Pagamentos com Interfaces](modulo-02-orientacao-a-objetos/dia-020) | ⬜ |
| 021 | [Composição: Carro e Motor](modulo-02-orientacao-a-objetos/dia-021) | ⬜ |
| 022 | [Biblioteca Pessoal](modulo-02-orientacao-a-objetos/dia-022) | ⬜ |
| 023 | [Enums Ricos](modulo-02-orientacao-a-objetos/dia-023) | ⬜ |
| 024 | [Classe Imutável de Dinheiro](modulo-02-orientacao-a-objetos/dia-024) | ⬜ |
| 025 | [Classes Aninhadas e Anônimas](modulo-02-orientacao-a-objetos/dia-025) | ⬜ |
| 026 | [Membros Estáticos e Singleton](modulo-02-orientacao-a-objetos/dia-026) | ⬜ |
| 027 | [Pacotes e Modificadores de Acesso](modulo-02-orientacao-a-objetos/dia-027) | ⬜ |
| 028 | [Sistema de Estacionamento](modulo-02-orientacao-a-objetos/dia-028) | ⬜ |
| 029 | [RPG de Turnos no Console](modulo-02-orientacao-a-objetos/dia-029) | ⬜ |
| 030 | [Mini Projeto: Sistema Escolar](modulo-02-orientacao-a-objetos/dia-030) | ⬜ |

### Módulo 03 · Coleções e Generics

| Dia | Projeto | Status |
|---|---|---|
| 031 | [Lista de Compras com ArrayList](modulo-03-colecoes-e-generics/dia-031) | ⬜ |
| 032 | [Agenda de Contatos com HashMap](modulo-03-colecoes-e-generics/dia-032) | ⬜ |
| 033 | [Contador de Palavras](modulo-03-colecoes-e-generics/dia-033) | ⬜ |
| 034 | [Conjuntos: Duplicatas e Operações](modulo-03-colecoes-e-generics/dia-034) | ⬜ |
| 035 | [Fila de Atendimento](modulo-03-colecoes-e-generics/dia-035) | ⬜ |
| 036 | [Validador de Expressões com Pilha](modulo-03-colecoes-e-generics/dia-036) | ⬜ |
| 037 | [Ordenação com Comparator](modulo-03-colecoes-e-generics/dia-037) | ⬜ |
| 038 | [Generics: Caixa e Par](modulo-03-colecoes-e-generics/dia-038) | ⬜ |
| 039 | [Repositório Genérico em Memória](modulo-03-colecoes-e-generics/dia-039) | ⬜ |
| 040 | [Cache LRU](modulo-03-colecoes-e-generics/dia-040) | ⬜ |
| 041 | [Coleções Imutáveis e Sequenciadas](modulo-03-colecoes-e-generics/dia-041) | ⬜ |
| 042 | [Equals e HashCode na Prática](modulo-03-colecoes-e-generics/dia-042) | ⬜ |
| 043 | [Planilha Simples](modulo-03-colecoes-e-generics/dia-043) | ⬜ |
| 044 | [Rede de Amizades](modulo-03-colecoes-e-generics/dia-044) | ⬜ |
| 045 | [Mini Projeto: Gerenciador de Estoque](modulo-03-colecoes-e-generics/dia-045) | ⬜ |

### Módulo 04 · Exceções, Arquivos e I/O

| Dia | Projeto | Status |
|---|---|---|
| 046 | [Tratamento de Exceções](modulo-04-excecoes-arquivos-io/dia-046) | ⬜ |
| 047 | [Exceções de Negócio](modulo-04-excecoes-arquivos-io/dia-047) | ⬜ |
| 048 | [Try-with-resources](modulo-04-excecoes-arquivos-io/dia-048) | ⬜ |
| 049 | [Leitura e Escrita de Arquivos](modulo-04-excecoes-arquivos-io/dia-049) | ⬜ |
| 050 | [Processador de CSV](modulo-04-excecoes-arquivos-io/dia-050) | ⬜ |
| 051 | [Organizador de Arquivos](modulo-04-excecoes-arquivos-io/dia-051) | ⬜ |
| 052 | [Mini grep](modulo-04-excecoes-arquivos-io/dia-052) | ⬜ |
| 053 | [Serialização de Objetos](modulo-04-excecoes-arquivos-io/dia-053) | ⬜ |
| 054 | [Arquivos de Configuração](modulo-04-excecoes-arquivos-io/dia-054) | ⬜ |
| 055 | [Monitor de Pasta](modulo-04-excecoes-arquivos-io/dia-055) | ⬜ |
| 056 | [Compactador ZIP](modulo-04-excecoes-arquivos-io/dia-056) | ⬜ |
| 057 | [Arquivo Binário de Registros](modulo-04-excecoes-arquivos-io/dia-057) | ⬜ |
| 058 | [Expressões Regulares](modulo-04-excecoes-arquivos-io/dia-058) | ⬜ |
| 059 | [Analisador de Logs](modulo-04-excecoes-arquivos-io/dia-059) | ⬜ |
| 060 | [Mini Projeto: Diário Pessoal](modulo-04-excecoes-arquivos-io/dia-060) | ⬜ |

### Módulo 05 · Java Moderno e Programação Funcional

| Dia | Projeto | Status |
|---|---|---|
| 061 | [Lambdas e Interfaces Funcionais](modulo-05-java-moderno/dia-061) | ⬜ |
| 062 | [Streams: Primeiros Passos](modulo-05-java-moderno/dia-062) | ⬜ |
| 063 | [Collectors Avançados](modulo-05-java-moderno/dia-063) | ⬜ |
| 064 | [Optional sem Mistério](modulo-05-java-moderno/dia-064) | ⬜ |
| 065 | [Records](modulo-05-java-moderno/dia-065) | ⬜ |
| 066 | [Sealed Classes e Pattern Matching](modulo-05-java-moderno/dia-066) | ⬜ |
| 067 | [Datas e Horas com java.time](modulo-05-java-moderno/dia-067) | ⬜ |
| 068 | [Text Blocks e Formatação](modulo-05-java-moderno/dia-068) | ⬜ |
| 069 | [Streams Infinitos e Geradores](modulo-05-java-moderno/dia-069) | ⬜ |
| 070 | [Programação Funcional na Prática](modulo-05-java-moderno/dia-070) | ⬜ |
| 071 | [Streams Paralelos](modulo-05-java-moderno/dia-071) | ⬜ |
| 072 | [Stream Gatherers](modulo-05-java-moderno/dia-072) | ⬜ |
| 073 | [Análise de Dados com Streams](modulo-05-java-moderno/dia-073) | ⬜ |
| 074 | [Modernizando Código Legado](modulo-05-java-moderno/dia-074) | ⬜ |
| 075 | [Mini Projeto: Analisador Financeiro](modulo-05-java-moderno/dia-075) | ⬜ |

### Módulo 06 · Algoritmos e Estruturas de Dados

| Dia | Projeto | Status |
|---|---|---|
| 076 | [Busca Linear e Binária](modulo-06-algoritmos/dia-076) | ⬜ |
| 077 | [Ordenações Simples](modulo-06-algoritmos/dia-077) | ⬜ |
| 078 | [Merge Sort e Quick Sort](modulo-06-algoritmos/dia-078) | ⬜ |
| 079 | [Lista Ligada do Zero](modulo-06-algoritmos/dia-079) | ⬜ |
| 080 | [Pilha e Fila do Zero](modulo-06-algoritmos/dia-080) | ⬜ |
| 081 | [Tabela Hash do Zero](modulo-06-algoritmos/dia-081) | ⬜ |
| 082 | [Árvore Binária de Busca](modulo-06-algoritmos/dia-082) | ⬜ |
| 083 | [Heap e Fila de Prioridade](modulo-06-algoritmos/dia-083) | ⬜ |
| 084 | [Grafos: Busca em Largura e Profundidade](modulo-06-algoritmos/dia-084) | ⬜ |
| 085 | [Menor Caminho com Dijkstra](modulo-06-algoritmos/dia-085) | ⬜ |
| 086 | [Recursão e Backtracking](modulo-06-algoritmos/dia-086) | ⬜ |
| 087 | [Programação Dinâmica](modulo-06-algoritmos/dia-087) | ⬜ |
| 088 | [Trie e Autocomplete](modulo-06-algoritmos/dia-088) | ⬜ |
| 089 | [Algoritmos com Strings](modulo-06-algoritmos/dia-089) | ⬜ |
| 090 | [Mini Projeto: Resolvedor de Labirintos](modulo-06-algoritmos/dia-090) | ⬜ |

### Módulo 07 · Concorrência e Paralelismo

| Dia | Projeto | Status |
|---|---|---|
| 091 | [Threads Básicas](modulo-07-concorrencia/dia-091) | ⬜ |
| 092 | [Condição de Corrida](modulo-07-concorrencia/dia-092) | ⬜ |
| 093 | [Produtor e Consumidor](modulo-07-concorrencia/dia-093) | ⬜ |
| 094 | [ExecutorService e Pools de Threads](modulo-07-concorrencia/dia-094) | ⬜ |
| 095 | [Callable e Future](modulo-07-concorrencia/dia-095) | ⬜ |
| 096 | [CompletableFuture](modulo-07-concorrencia/dia-096) | ⬜ |
| 097 | [Locks e Deadlocks](modulo-07-concorrencia/dia-097) | ⬜ |
| 098 | [Sincronizadores](modulo-07-concorrencia/dia-098) | ⬜ |
| 099 | [Coleções Concorrentes](modulo-07-concorrencia/dia-099) | ⬜ |
| 100 | [Fork/Join](modulo-07-concorrencia/dia-100) | ⬜ |
| 101 | [Virtual Threads](modulo-07-concorrencia/dia-101) | ⬜ |
| 102 | [Concorrência Estruturada e Scoped Values](modulo-07-concorrencia/dia-102) | ⬜ |
| 103 | [Agendador de Tarefas](modulo-07-concorrencia/dia-103) | ⬜ |
| 104 | [Modelo de Memória do Java](modulo-07-concorrencia/dia-104) | ⬜ |
| 105 | [Mini Projeto: Web Crawler Concorrente](modulo-07-concorrencia/dia-105) | ⬜ |

### Módulo 08 · Banco de Dados, Redes e Interfaces

| Dia | Projeto | Status |
|---|---|---|
| 106 | [JDBC Básico](modulo-08-banco-redes-interfaces/dia-106) | ⬜ |
| 107 | [Padrão DAO com Transações](modulo-08-banco-redes-interfaces/dia-107) | ⬜ |
| 108 | [Pool de Conexões](modulo-08-banco-redes-interfaces/dia-108) | ⬜ |
| 109 | [Cliente HTTP](modulo-08-banco-redes-interfaces/dia-109) | ⬜ |
| 110 | [JSON com Jackson](modulo-08-banco-redes-interfaces/dia-110) | ⬜ |
| 111 | [Servidor HTTP com a API do JDK](modulo-08-banco-redes-interfaces/dia-111) | ⬜ |
| 112 | [Chat com Sockets TCP](modulo-08-banco-redes-interfaces/dia-112) | ⬜ |
| 113 | [Comunicação com UDP](modulo-08-banco-redes-interfaces/dia-113) | ⬜ |
| 114 | [Servidor HTTP com Sockets Puros](modulo-08-banco-redes-interfaces/dia-114) | ⬜ |
| 115 | [Leitor de RSS com XML](modulo-08-banco-redes-interfaces/dia-115) | ⬜ |
| 116 | [Calculadora com Swing](modulo-08-banco-redes-interfaces/dia-116) | ⬜ |
| 117 | [App de Tarefas com JavaFX](modulo-08-banco-redes-interfaces/dia-117) | ⬜ |
| 118 | [Criptografia e Hash](modulo-08-banco-redes-interfaces/dia-118) | ⬜ |
| 119 | [Reflection e Anotações](modulo-08-banco-redes-interfaces/dia-119) | ⬜ |
| 120 | [Mini Projeto: Framework Web Próprio](modulo-08-banco-redes-interfaces/dia-120) | ⬜ |

### Módulo 09 · Engenharia de Software: Ferramentas, Testes e Padrões

| Dia | Projeto | Status |
|---|---|---|
| 121 | [Projeto Maven do Zero](modulo-09-engenharia-de-software/dia-121) | ⬜ |
| 122 | [Testes com JUnit 5](modulo-09-engenharia-de-software/dia-122) | ⬜ |
| 123 | [Dublês de Teste com Mockito](modulo-09-engenharia-de-software/dia-123) | ⬜ |
| 124 | [TDD com Katas](modulo-09-engenharia-de-software/dia-124) | ⬜ |
| 125 | [Logs Profissionais](modulo-09-engenharia-de-software/dia-125) | ⬜ |
| 126 | [Padrões Criacionais](modulo-09-engenharia-de-software/dia-126) | ⬜ |
| 127 | [Padrões Estruturais](modulo-09-engenharia-de-software/dia-127) | ⬜ |
| 128 | [Padrões Comportamentais](modulo-09-engenharia-de-software/dia-128) | ⬜ |
| 129 | [SOLID na Prática](modulo-09-engenharia-de-software/dia-129) | ⬜ |
| 130 | [Refatoração de Código Legado](modulo-09-engenharia-de-software/dia-130) | ⬜ |
| 131 | [Arquitetura Hexagonal sem Framework](modulo-09-engenharia-de-software/dia-131) | ⬜ |
| 132 | [Módulos do Java e jlink](modulo-09-engenharia-de-software/dia-132) | ⬜ |
| 133 | [Benchmark com JMH](modulo-09-engenharia-de-software/dia-133) | ⬜ |
| 134 | [Profiling e Memória da JVM](modulo-09-engenharia-de-software/dia-134) | ⬜ |
| 135 | [Mini Projeto: Biblioteca Open Source](modulo-09-engenharia-de-software/dia-135) | ⬜ |

### Módulo 10 · Projetos Integradores de Portfólio

| Dia | Projeto | Status |
|---|---|---|
| 136 | [Sistema Bancário](modulo-10-projetos-integradores/dia-136) | ⬜ |
| 137 | [Gerenciador de Tarefas Desktop](modulo-10-projetos-integradores/dia-137) | ⬜ |
| 138 | [Ponto de Venda (PDV)](modulo-10-projetos-integradores/dia-138) | ⬜ |
| 139 | [Jogo 2D](modulo-10-projetos-integradores/dia-139) | ⬜ |
| 140 | [Chat Multiusuário com Interface](modulo-10-projetos-integradores/dia-140) | ⬜ |
| 141 | [Servidor HTTP Completo](modulo-10-projetos-integradores/dia-141) | ⬜ |
| 142 | [Banco de Dados Chave-Valor](modulo-10-projetos-integradores/dia-142) | ⬜ |
| 143 | [Interpretador de uma Linguagem Simples](modulo-10-projetos-integradores/dia-143) | ⬜ |
| 144 | [Gerenciador de Senhas](modulo-10-projetos-integradores/dia-144) | ⬜ |
| 145 | [Reservas de Cinema](modulo-10-projetos-integradores/dia-145) | ⬜ |
| 146 | [Motor de Busca de Documentos](modulo-10-projetos-integradores/dia-146) | ⬜ |
| 147 | [Simulador de Elevadores](modulo-10-projetos-integradores/dia-147) | ⬜ |
| 148 | [Mini Git](modulo-10-projetos-integradores/dia-148) | ⬜ |
| 149 | [Emulador CHIP-8](modulo-10-projetos-integradores/dia-149) | ⬜ |
| 150 | [Projeto Final: Seu Próprio Produto](modulo-10-projetos-integradores/dia-150) | ⬜ |

---

## 🌟 Projetos em destaque

> Preencha conforme for concluindo os projetos de que mais se orgulha.

| Projeto | O que demonstra | Link |
|---|---|---|
| Banco de Dados Chave-Valor | Persistência, índices, redes e recuperação após falhas | [dia-142](modulo-10-projetos-integradores/dia-142) |
| Interpretador de uma Linguagem Simples | Lexer, parser, AST e sealed classes | [dia-143](modulo-10-projetos-integradores/dia-143) |
| Web Crawler Concorrente | Virtual Threads, HttpClient e coleções concorrentes | [dia-105](modulo-07-concorrencia/dia-105) |

---

## 📝 Modelo de README para cada projeto

<details>
<summary>Clique para ver o modelo</summary>

```markdown
# Dia 000 · Nome do Projeto

**Módulo:** 00 · Nome do Módulo
**Data:** DD/MM/AAAA
**Status:** ✅ Concluído | ⭐ Desafio extra feito

## Objetivo
O que este projeto resolve, em uma ou duas frases.

## Tecnologias
- Java 21
- (bibliotecas usadas)

## Funcionalidades
- [x] Requisito 1
- [x] Requisito 2
- [ ] Desafio extra

## Como executar
    java src/Main.java

## Exemplo de uso
(saída do console, print ou GIF)

## O que aprendi
- Ponto 1
- Ponto 2

## Dificuldades e como resolvi
Descreva o maior obstáculo do dia e a solução.
```

</details>

---

## 💡 Aprendizados da jornada

> Registre aqui, a cada módulo, as lições mais importantes.

- **Módulo 01:** ...
- **Módulo 02:** ...

---

## 🤝 Contato

- **LinkedIn:** [seu-perfil](https://www.linkedin.com/in/seu-perfil)
- **E-mail:** seu.email@exemplo.com

Se este repositório te inspirou a começar o seu desafio, deixe uma ⭐ e me marque no LinkedIn!

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
