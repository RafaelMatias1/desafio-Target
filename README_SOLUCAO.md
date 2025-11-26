# 🎯 Resolução dos Desafios Técnicos

Este projeto contém a implementação completa dos 3 desafios propostos, desenvolvidos em Java com foco em qualidade, manutenibilidade e boas práticas de programação.

## 📋 Índice

- [Visão Geral](#visão-geral)
- [Desafios Implementados](#desafios-implementados)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Como Executar](#como-executar)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Detalhamento dos Desafios](#detalhamento-dos-desafios)

## 🎯 Visão Geral

Este repositório apresenta soluções profissionais para três desafios de programação, demonstrando capacidade técnica em:

- Manipulação e processamento de dados JSON
- Lógica de negócio complexa
- Gerenciamento de estado e persistência
- Cálculos financeiros e matemáticos
- Organização e estruturação de código

## 🚀 Desafios Implementados

### 1️⃣ Sistema de Cálculo de Comissões
Sistema completo para processamento de vendas e cálculo automático de comissões por vendedor.

**Regras de Negócio:**
- Vendas < R$ 100,00: Sem comissão
- Vendas entre R$ 100,00 e R$ 499,99: 1% de comissão
- Vendas ≥ R$ 500,00: 5% de comissão

**Funcionalidades:**
- ✅ Leitura e parsing de dados JSON
- ✅ Cálculo individual e agregado de comissões
- ✅ Relatório detalhado por vendedor
- ✅ Totalizadores gerais

### 2️⃣ Sistema de Gerenciamento de Estoque
Sistema robusto para controle de movimentações de entrada e saída de produtos.

**Funcionalidades:**
- ✅ Registro de entrada e saída de produtos
- ✅ Identificador único para cada movimentação
- ✅ Descrição detalhada das operações
- ✅ Validação de estoque disponível
- ✅ Histórico completo de movimentações
- ✅ Relatório de posição atual do estoque
- ✅ Timestamp automático

### 3️⃣ Calculadora de Juros e Multas
Sistema para cálculo de juros sobre valores vencidos.

**Regras de Negócio:**
- Taxa de multa: 2,5% ao dia
- Cálculo baseado na diferença entre data de vencimento e data atual

**Funcionalidades:**
- ✅ Cálculo automático de dias de atraso
- ✅ Aplicação de multa proporcional
- ✅ Relatório detalhado com valores
- ✅ Validação de datas
- ✅ Suporte a múltiplos cenários

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17+
- **JSON Processing:** org.json
- **Date/Time API:** Java Time API (java.time)
- **Collections:** HashMap, ArrayList
- **Formatação:** DateTimeFormatter, String.format

## 📦 Como Executar

### Pré-requisitos

```bash
# Java JDK 17 ou superior instalado
java -version

# Biblioteca org.json (incluída no projeto)
```

### Compilação

```bash
# Navegar até o diretório src
cd src

# Compilar todos os arquivos
javac -cp .:json.jar *.java

# Ou compilar individualmente
javac CalculoComissao.java
javac GerenciamentoEstoque.java
javac CalculoJuros.java
javac Main.java
```

### Execução

#### Executar todos os desafios:
```bash
java -cp .:json.jar Main
```

#### Executar desafios individualmente:
```bash
# Desafio 1 - Comissões
java -cp .:json.jar CalculoComissao

# Desafio 2 - Estoque
java -cp .:json.jar GerenciamentoEstoque

# Desafio 3 - Juros
java -cp .:json.jar CalculoJuros
```

## 📁 Estrutura do Projeto

```
Desafio/
├── src/
│   ├── Main.java                    # Executor principal
│   ├── CalculoComissao.java         # Desafio 1
│   ├── GerenciamentoEstoque.java    # Desafio 2
│   ├── CalculoJuros.java            # Desafio 3
│   └── json.jar                     # Biblioteca JSON
├── Readme.md                        # Enunciado dos desafios
└── README_SOLUCAO.md               # Este arquivo
```

## 📊 Detalhamento dos Desafios

### Desafio 1: Cálculo de Comissões

**Entrada:** JSON com lista de vendas por vendedor

**Processamento:**
1. Parse do JSON de vendas
2. Agrupamento por vendedor
3. Aplicação das regras de comissão
4. Cálculo de totalizadores

**Saída:** Relatório formatado com:
- Total de vendas por vendedor
- Comissão calculada por vendedor
- Totais gerais

**Exemplo de Saída:**
```
=================================================
     RELATÓRIO DE COMISSÕES - TIME COMERCIAL
=================================================

Vendedor: João Silva
  Total em Vendas: R$ 11.735,50
  Comissão Total:  R$ 563,80
-------------------------------------------------

TOTAL GERAL DE VENDAS: R$ 45.234,20
TOTAL GERAL DE COMISSÕES: R$ 2.187,45
=================================================
```

### Desafio 2: Gerenciamento de Estoque

**Entrada:** JSON com produtos e estoque inicial

**Funcionalidades Implementadas:**
- `registrarEntrada()`: Adiciona produtos ao estoque
- `registrarSaida()`: Remove produtos do estoque
- `exibirEstoqueAtual()`: Mostra posição atual
- `exibirHistorico()`: Lista todas as movimentações

**Cada Movimentação Contém:**
- ID único sequencial
- Data/hora automática
- Tipo (ENTRADA/SAÍDA)
- Código e descrição do produto
- Quantidade movimentada
- Estoque anterior e atual
- Descrição da operação

**Exemplo de Saída:**
```
-------------------------------------------------
MOVIMENTAÇÃO REGISTRADA COM SUCESSO!
-------------------------------------------------
ID da Movimentação: #1
Data/Hora: 26/11/2025 14:30:25
Tipo: ENTRADA
Produto: [101] Caneta Azul
Quantidade: 50 unidades
Descrição: Compra fornecedor - NF 12345
-------------------------------------------------
Estoque Anterior: 150
Estoque Atual:    200
Variação: +50
-------------------------------------------------
```

### Desafio 3: Cálculo de Juros

**Entrada:**
- Valor original
- Data de vencimento

**Processamento:**
1. Cálculo de dias de atraso
2. Aplicação da taxa (2,5% ao dia)
3. Cálculo do valor total

**Saída:** Relatório detalhado com:
- Valor original
- Dias de atraso
- Taxa aplicada
- Valor da multa
- Valor total a pagar
- Percentual de acréscimo

**Exemplo de Saída:**
```
-------------------------------------------------
Valor Original: R$ 1000.00
Data de Vencimento: 15/11/2025
Data Atual: 26/11/2025

⚠️  Status: PAGAMENTO EM ATRASO
Dias de Atraso: 11 dias
Taxa de Multa Aplicada: 27.50% (2.5% x 11 dias)

Valor Original:     R$    1000.00
Valor da Multa:     R$     275.00
                    ----------------
Valor Total a Pagar: R$    1275.00

Acréscimo: +27.50%
-------------------------------------------------
```

## 🎨 Diferenciais da Implementação

### Qualidade de Código
- ✅ Código limpo e bem documentado
- ✅ Nomenclatura clara e consistente
- ✅ Separação de responsabilidades
- ✅ Tratamento de erros
- ✅ Validações de entrada

### Funcionalidades Extras
- ✅ Relatórios formatados e profissionais
- ✅ Validação de estoque insuficiente
- ✅ Timestamps automáticos
- ✅ Histórico de operações
- ✅ Modo de demonstração interativo

### Boas Práticas
- ✅ Uso de classes auxiliares
- ✅ Constantes configuráveis
- ✅ Métodos reutilizáveis
- ✅ Código testável
- ✅ Formatação consistente

## 📝 Observações Técnicas

1. **JSON Processing**: Utilizei a biblioteca org.json para parsing eficiente dos dados
2. **Date API**: Uso da Java Time API moderna para manipulação de datas
3. **Collections**: HashMap para agrupamentos e ArrayList para históricos
4. **Formatação**: NumberFormat e String.format para apresentação profissional
5. **Validações**: Implementadas em todos os pontos críticos

## 🔄 Possíveis Melhorias Futuras

- [ ] Persistência em banco de dados
- [ ] Interface gráfica (GUI)
- [ ] API REST para integração
- [ ] Testes unitários automatizados
- [ ] Exportação de relatórios em PDF
- [ ] Dashboard com gráficos

## 👤 Autor

Projeto desenvolvido como resolução dos desafios técnicos propostos.

---

**Nota:** Todos os desafios foram implementados seguindo as especificações solicitadas, com funcionalidades adicionais para demonstrar capacidade técnica e atenção aos detalhes.
