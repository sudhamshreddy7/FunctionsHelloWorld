# ☁️ Java Spring Boot Azure Function

This project demonstrates how to deploy a **simple Java Spring Boot application** as an **Azure Function**.  
The function responds to HTTP requests (GET or POST), prints the message to logs, and returns a success response.

---

## 📘 Table of Contents
1. [Overview](#overview)
2. [Requirements](#requirements)
3. [Azure Setup](#azure-setup)
4. [Build and Run Locally](#build-and-run-locally)
5. [Deploy to Azure](#deploy-to-azure)
6. [Test the Azure Function](#test-the-azure-function)
7. [Testing Data](#testing-data)
8. [Troubleshooting](#troubleshooting)
9. [Cleanup](#cleanup)
10. [Common Commands](#common-commands)
11. [Notes](#notes)
12. [Example Endpoint](#example-endpoint)
13. [Author](#author)
14. [License](#license)

---

## 🧩 Overview

This project provides a starting template to deploy a **Java Spring Boot application** to **Azure Functions**.  
The Function prints a custom message when triggered and returns a `"Message processed successfully."` response.

---

## ⚙️ Requirements

Before you begin, ensure you have the following installed:

| Tool | Version | Description |
|------|----------|-------------|
| **Java** | 17 or later | Required to build the project |
| **Maven** | 3.8+ | Dependency & build management |
| **Azure CLI** | 2.60+ | For managing Azure subscriptions and resources |
| **Azure Functions Core Tools** | 4.x | To run and test Functions locally |
| **Azure Subscription** | Active (e.g., *Azure for Students*) | Required for deployment |

---

## 🔐 Azure Setup

### Step 1 — Login to Azure
```bash
az login
```
### Step 2 — View your subscriptions
```bash
az account list -o table
```
### Step 3 — Set your active subscription
```bash
az account set --subscription "Azure for Students"
```

## Build and Run Locally
1. Step 1 — Check Java and Maven installation
```bash
java -version
mvn -v
```
2. Build the project
```bash
mvn clean package
mvn azure-functions:run
```
You’ll see logs like:
```bash 
Listening on http://0.0.0.0:7071
Functions:

        MessageFunction: [GET,POST] http://localhost:7071/api/MessageFunction
```

## ☁️ Deploy to Azure
1. Step 1 — Deploy using Maven
```bash
mvn azure-functions:deploy
```
## Testing:
1. GET Request:
```curl "https://java-function-spring-example.azurewebsites.net/api/MessageFunction?message=HelloWorld"
```