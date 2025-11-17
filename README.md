# 🏍️ Sistema Moto Taxi

<div align="center">
  
  ![Moto Taxi Banner](https://img.shields.io/badge/Moto%20Taxi-Sistema%20de%20Gerenciamento-ff6b00?style=flat-square&logo=java)
  
  [![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow?style=flat-square)](https://github.com/Feliips/SistemaMotoTaxi)
  [![Linguagem](https://img.shields.io/badge/Linguagem-Java-FF6B00?style=flat-square&logo=java&logoColor=white)](https://www.java.com/)
  [![Versão](https://img.shields.io/badge/Versão-1.0.0-blue?style=flat-square)](https://github.com/Feliips/SistemaMotoTaxi/releases)
  [![Licença](https://img.shields.io/badge/Licença-MIT-green?style=flat-square)](LICENSE)
  
</div>

---

## 📋 Índice

- [Descrição do Projeto](#descrição-do-projeto)
- [Funcionalidades](#-funcionalidades)
- [Demonstração da Aplicação](#-demonstração-da-aplicação)
- [Acesso ao Projeto](#-acesso-ao-projeto)

---

## 📝 Descrição do Projeto

O **Sistema Moto Taxi** é uma aplicação desktop desenvolvida em Java que gerencia operações de um serviço de moto táxi. O sistema permite o controle de passageiros, motoristas (moto taxistas), gerenciamento de corridas e cálculo de tarifas de forma organizada e eficiente.

A aplicação segue princípios de programação orientada a objetos, com uma arquitetura bem estruturada em camadas (Model, Service e Util), facilitando manutenção, expansão e testes do código.

**Nível Técnico:** Aplicação console interativa com persistência de dados em listas gerenciadas, implementação de padrões de design (Service Layer Pattern) e validação de dados de entrada.

---

## ⚡ Funcionalidades

### 🎯 Funcionalidades Implementadas

- **Gerenciamento de Usuários**

  - Cadastro de passageiros
  - Cadastro de moto taxistas
  - Armazenamento de dados pessoais (nome, email, CPF, telefone, etc.)
  - Edição de perfil
  - Busca por nome
  - Listagem por perfil (Passageiro/Moto-taxista)

- **Gerenciamento de Corridas**

  - Agendamento de novas corridas
  - Associação de motorista e passageiro
  - Cálculo automático de tarifa
  - Reivindicação de corridas
  - Avaliação de corridas
  - Histórico completo de corridas
  - Filtros por data e status

- **Menu Interativo**

  - Interface amigável baseada em console
  - Navegação intuitiva
  - Validação de dados de entrada
  - 17 opções de operação

- **Serviços de Negócio**
  - Lógica de validação de usuários
  - Cálculo de tarifas de corridas
  - Gerenciamento centralizado de dados
  - Relatórios detalhados

---

## 📸 Demonstração da Aplicação

### Menu Principal

```
════════════════════════════════════════════════════════════════
                  🏍️ SISTEMA MOTO TAXI 🏍️
════════════════════════════════════════════════════════════════

Escolha uma opção:
1  - Cadastrar Passageiro
2  - Cadastrar Moto-taxista
3  - Agendar Corrida
4  - Reivindicar Corrida
5  - Avaliar Corrida
6  - Listar Corridas
7  - Listar Corridas por Data
8  - Listar Corridas por Status
9  - Listar Todos os Usuários
10 - Buscar Usuário por Nome
11 - Listar Usuários por Perfil
12 - Editar perfil do Passageiro
13 - Editar perfil do Moto-taxista
14 - Excluir Corrida (se não reivindicada)
15 - Relatório de Corridas de um Moto-taxista
16 - Relatório de uma Corrida
17 - Relatório de Corridas Não Reivindicadas
0  - Sair

Digite sua escolha: █
```

### Fluxo de Operação

**1. Cadastro de Passageiro**

```
➜ Cadastro de Passageiro
Nome: João Silva
Email: joao@email.com
CPF: 123.456.789-10
Telefone: (11) 98765-4321
Endereço: Rua A, 123

✅ Passageiro cadastrado com sucesso!
ID: 1 | Nome: João Silva
```

**2. Cadastro de Moto-taxista**

```
➜ Cadastro de Moto-taxista
Nome: Carlos Santos
Email: carlos@email.com
CPF: 987.654.321-09
Telefone: (11) 99876-5432
Placa da Moto: ABC-1234
Ano da Moto: 2022

✅ Moto-taxista cadastrado com sucesso!
ID: 2 | Nome: Carlos Santos | Placa: ABC-1234
```

**3. Agendamento de Corrida**

```
➜ Agendar Corrida
ID do Passageiro: 1
Origem: Rua A, 123
Destino: Avenida B, 456
Data: 16/11/2025
Hora: 14:30

✅ Corrida agendada com sucesso!
Corrida ID: 1 | Status: AGUARDANDO | Tarifa: R$ 45,00
```

**4. Relatório de Corridas**

```
════════════════════════════════════════════════════════════════
              RELATÓRIO DE CORRIDAS AGENDADAS
════════════════════════════════════════════════════════════════

ID: 1
Passageiro: João Silva (ID: 1)
Moto-taxista: Carlos Santos (ID: 2) [Não reivindicada]
Origem: Rua A, 123
Destino: Avenida B, 456
Data: 16/11/2025 às 14:30
Tarifa: R$ 45,00
Status: AGUARDANDO
Avaliação: Não avaliada

════════════════════════════════════════════════════════════════
```

---

## 📦 Acesso ao Projeto

### Pré-requisitos

- **Java 8** ou superior instalado
- **Git** (opcional, para clonar o repositório)

### Instalação e Execução

#### 1️⃣ Clonar o Repositório

```bash
git clone https://github.com/Feliips/SistemaMotoTaxi.git
cd SistemaMotoTaxi
```

#### 2️⃣ Compilar o Projeto

```bash
# Windows (Command Prompt ou PowerShell)
javac -d bin -encoding UTF-8 $(Get-ChildItem -Path . -Filter *.java -Recurse | ForEach-Object {$_.FullName})

# Linux/macOS
javac -d bin -encoding UTF-8 $(find . -name "*.java")
```

#### 3️⃣ Executar a Aplicação

```bash
# Windows
java -cp bin Main

# Linux/macOS
java -cp bin Main
```

### Estrutura de Pastas

```
SistemaMotoTaxi/
├── Main.java                  # Classe principal
├── model/                     # Modelos de dados
│   ├── Usuario.java          # Classe base para usuários
│   ├── Passageiro.java       # Classe de passageiro
│   ├── MotoTaxista.java      # Classe de moto-taxista
│   └── Corrida.java          # Classe de corrida
├── service/                   # Serviços de negócio
│   ├── AppService.java       # Serviço principal da aplicação
│   ├── UserService.java      # Serviço de gerenciamento de usuários
│   └── CorridaService.java   # Serviço de gerenciamento de corridas
├── util/                      # Utilitários
│   ├── Menu.java             # Interface do menu
│   └── Validador.java        # Validações de entrada
└── bin/                       # Arquivos compilados (gerado)
```

### Exemplo de Uso Completo

```bash
# 1. Compilar
javac -d bin -encoding UTF-8 $(Get-ChildItem -Path . -Filter *.java -Recurse | ForEach-Object {$_.FullName})

# 2. Executar
java -cp bin Main

# 3. No menu, escolha:
# Opção 1: Cadastrar Passageiro
# Opção 2: Cadastrar Moto-taxista
# Opção 3: Agendar Corrida
# Opção 6: Listar Corridas
```

---

<div align="center">

**[Voltar ao Topo](#-sistema-moto-taxi)**

</div>
