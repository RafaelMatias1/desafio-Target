#!/bin/bash

# Script para configurar o ambiente e executar o projeto

echo "=========================================="
echo "   CONFIGURANDO AMBIENTE DO PROJETO"
echo "=========================================="
echo ""

# Verifica se Java está instalado
if ! command -v java &> /dev/null; then
    echo "❌ ERRO: Java não está instalado!"
    echo "Por favor, instale o Java JDK 17 ou superior."
    exit 1
fi

echo "✓ Java encontrado:"
java -version
echo ""

# Verifica se javac está instalado
if ! command -v javac &> /dev/null; then
    echo "❌ ERRO: Compilador Java (javac) não encontrado!"
    echo "Por favor, instale o Java JDK completo."
    exit 1
fi

echo "✓ Compilador Java encontrado"
echo ""

# Baixa a biblioteca JSON se não existir
if [ ! -f "src/json-20240303.jar" ]; then
    echo "📦 Baixando biblioteca org.json..."
    cd src
    curl -L -o json-20240303.jar "https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar"
    if [ $? -eq 0 ]; then
        echo "✓ Biblioteca baixada com sucesso!"
    else
        echo "❌ Erro ao baixar biblioteca. Baixe manualmente de:"
        echo "https://mvnrepository.com/artifact/org.json/json"
        exit 1
    fi
    cd ..
else
    echo "✓ Biblioteca JSON já está presente"
fi

echo ""
echo "=========================================="
echo "        COMPILANDO O PROJETO"
echo "=========================================="
echo ""

cd src

# Compila os arquivos Java
echo "Compilando CalculoComissao.java..."
javac -cp .:json-20240303.jar CalculoComissao.java

echo "Compilando GerenciamentoEstoque.java..."
javac -cp .:json-20240303.jar GerenciamentoEstoque.java

echo "Compilando CalculoJuros.java..."
javac CalculoJuros.java

echo "Compilando Main.java..."
javac -cp .:json-20240303.jar Main.java

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Compilação concluída com sucesso!"
    echo ""
    echo "=========================================="
    echo "        EXECUTANDO O PROJETO"
    echo "=========================================="
    echo ""
    
    # Executa o programa principal
    java -cp .:json-20240303.jar Main
    
else
    echo "❌ Erro na compilação!"
    exit 1
fi

cd ..
