# 🚀 Projeto Kotlin com Gradle + Docker

Projeto simples para execução de código Kotlin usando **Gradle Wrapper** e opcionalmente **Docker**.

---

# 📁 Estrutura do projeto

```
.
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
├── gradle/
│   └── wrapper/
├── docker-compose.yml
├── Dockerfile
└── src/
    └── main/
        └── kotlin/
            ├── Main.kt
            └── Somar.kt
```

---

# ⚙️ Pré-requisitos

## ✔️ Opção 1 (RECOMENDADO - desenvolvimento local)

* Java 17+ instalado

👉 **Não precisa instalar Gradle**

---

## ✔️ Opção 2 (Docker)

* Docker
* Docker Compose

---

# ▶️ Como executar (modo rápido - local)

## 1. Dar permissão ao wrapper (Linux/Mac)

```
chmod +x gradlew
```

---

## 2. Executar

```
./gradlew run
```

👉 Na primeira execução:

* Gradle será baixado automaticamente
* Pode demorar alguns segundos

👉 Próximas execuções:

* Muito mais rápidas

---

# 🐳 Executar com Docker

## 1. (Opcional) Criar arquivo `.env`

```
UID=1000
GID=1000
```

👉 Descubra com:

```
id -u
id -g
```

---

## 2. Subir container

```
docker compose run kotlin ./gradlew run
```

---

# ⚠️ Problemas comuns

## ❌ Permissão negada (.gradle)

Se aparecer erro como:

```
Permission denied
```

Execute:

```
rm -rf .gradle
```

ou:

```
sudo chown -R $USER:$USER .
```

---

## ❌ Execução lenta

Primeira execução sempre será mais lenta (download do Gradle).

---

# 🧠 Boas práticas

* Use `./gradlew` sempre (não use `gradle`)
* Evite rodar build dentro do Docker durante desenvolvimento
* Use Docker apenas para ambiente isolado ou produção

---

# 🚀 Resumo

| Cenário                | Comando                                   |
| ---------------------- | ----------------------------------------- |
| Desenvolvimento rápido | `./gradlew run`                           |
| Execução com Docker    | `docker compose run kotlin ./gradlew run` |

---

# 📌 Observação

Esse projeto foi feito para aprendizado e execução de classes Kotlin simples.

---

# ✨ Autor

Projeto de estudo Kotlin + Gradle + Docker
