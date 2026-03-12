#!/usr/bin/env bash

# Script per contare le linee di codice nei file .java dentro la cartella src

# se non esiste la cartella src, esci
if [ ! -d "src" ]; then
  echo "Errore: cartella 'src' non trovata nella directory corrente."
  exit 1
fi

echo "Conteggio linee di codice nei file .java sotto 'src':"
echo

# Trova tutti i file .java sotto src e conta le linee
find src -type f -name "*.java" -print0 \
  | xargs -0 wc -l \
  | sort -n