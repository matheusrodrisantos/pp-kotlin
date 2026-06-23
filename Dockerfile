FROM gradle:8.7-jdk21

WORKDIR /app

# copia tudo
COPY . .

# garante permissão do wrapper (se usar)
RUN gradle build

CMD ["gradle", "run"]