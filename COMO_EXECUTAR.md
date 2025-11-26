# 🚀 Como Executar - GUIA RÁPIDO

## Opção 1: Script Automático (Recomendado)

```bash
./executar.sh
```

Este script irá:
- ✅ Verificar se Java está instalado
- ✅ Baixar bibliotecas necessárias
- ✅ Compilar todo o projeto
- ✅ Executar todos os 3 desafios

## Opção 2: Manual

### 1. Compilar

```bash
cd src

# Compile cada arquivo:
javac -cp .:json-20240303.jar CalculoComissao.java
javac -cp .:json-20240303.jar GerenciamentoEstoque.java
javac CalculoJuros.java
javac -cp .:json-20240303.jar Main.java
```

### 2. Executar

#### Executar todos os desafios:
```bash
java -cp .:json-20240303.jar Main
```

#### Executar desafios individualmente:
```bash
# Desafio 1 - Comissões
java -cp .:json-20240303.jar CalculoComissao

# Desafio 2 - Estoque
java -cp .:json-20240303.jar GerenciamentoEstoque

# Desafio 3 - Juros
java CalculoJuros
```

## 📋 Pré-requisitos

- Java JDK 17 ou superior
- Terminal bash (Linux/Mac) ou prompt de comando (Windows)

## ✅ Verificar Java

```bash
java -version
javac -version
```

## 📦 Arquivos do Projeto

```
Desafio/
├── src/
│   ├── CalculoComissao.java         # Desafio 1 ✓
│   ├── GerenciamentoEstoque.java    # Desafio 2 ✓
│   ├── CalculoJuros.java            # Desafio 3 ✓
│   ├── Main.java                    # Executor principal
│   └── json-20240303.jar            # Biblioteca JSON
├── executar.sh                       # Script automático
└── README_SOLUCAO.md                # Documentação completa
```

## 🎯 Resultados Esperados

Cada desafio exibirá relatórios formatados com:
- ✅ Dados processados
- ✅ Cálculos realizados
- ✅ Resultados detalhados
- ✅ Totalizadores

## 🆘 Problemas Comuns

### "Java não encontrado"
Instale o Java JDK: https://www.oracle.com/java/technologies/downloads/

### "Biblioteca JSON não encontrada"
Execute: `./executar.sh` ou baixe manualmente de https://mvnrepository.com/artifact/org.json/json

### "Permissão negada no script"
Execute: `chmod +x executar.sh`

---

**Pronto para impressionar! 🚀**
