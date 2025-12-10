#!/bin/bash

# Actualizar sistema
sudo yum update -y

# Instalar Java 21 (Corretto)
sudo rpm --import https://yum.corretto.aws/corretto.key
sudo curl -L -o /etc/yum.repos.d/corretto.repo https://yum.corretto.aws/corretto.repo
sudo yum install -y java-21-amazon-corretto-devel

# Instalar MariaDB (Compatible con MySQL)
sudo yum install -y mariadb105-server
sudo systemctl start mariadb
sudo systemctl enable mariadb

# Crear Base de Datos
# NOTA: Este comando corre sin contraseña para root, que es el default en instalaciones nuevas de Amazon Linux MariaDB
mysql -u root -e "CREATE DATABASE IF NOT EXISTS huertohogar_db;"

echo "=================================================="
echo "¡Configuración Completa!"
echo "Versión de Java:"
java -version
echo "=================================================="
echo "Para ejecutar la app, sube tu archivo jar y ejecuta:"
echo "export DB_USERNAME=root"
echo "export DB_PASSWORD=" 
echo "export JWT_SECRET=PON_TU_SECRETO_SEGURO_AQUI"
echo "java -jar demo-0.0.1-SNAPSHOT.jar"
echo "=================================================="
