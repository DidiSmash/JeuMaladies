#!/bin/bash

# Script de test simple du jeu des maladies
cd D:\Projets\Cours\Java\test

# Chercher javac
if command -v javac &> /dev/null; then
    echo "Compilation..."
    javac -d target/classes src/main/java/org/example/*.java

    if [ $? -eq 0 ]; then
        echo "✓ Compilation réussie"
    else
        echo "✗ Erreur de compilation"
        exit 1
    fi
else
    echo "javac non trouvé. Assurez-vous que le JDK est installé et dans le PATH."
    exit 1
fi

