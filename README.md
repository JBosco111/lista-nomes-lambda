# Lista de Nomes Filtrados com Lambda — Java

Projeto de prática de **expressões Lambda** e **interfaces funcionais** em Java.

---

##  Estrutura

```
lista-nomes-lambda/
└── src/
    └── main/
        └── java/
            └── br/com/listanomes/
                ├── FiltroNome.java   ← Interface funcional personalizada
                └── Main.java         ← Lógica principal com Lambda + Stream
```

---

##  Conceitos praticados

| Conceito | Onde aparece |
|---|---|
| `@FunctionalInterface` | `FiltroNome.java` |
| Expressão Lambda | `nome -> nome.startsWith("A")` |
| `Stream.filter()` | `Main.java` |
| Method Reference | `filtroPorA::testar` (bônus) |

---

## ▶️ Como executar

### Via terminal (JDK 11+)
```bash
# Compilar
javac -d out src/main/java/br/com/listanomes/*.java

# Executar
java -cp out br.com.listanomes.Main
```

### Via IntelliJ IDEA
1. Abra a pasta `lista-nomes-lambda` como projeto Java
2. Marque `src/main/java` como *Sources Root*
3. Execute a classe `Main`

---

## 💡 Saída esperada

```
===========================================
  Lista de Nomes Filtrados com Lambda
===========================================
Todos os nomes: [Ana, Bruno, Carlos, Amanda, Beatriz, Antônio, Diego, Aline, Fernanda, Augusto]

Nomes que começam com 'A':
  -> Ana
  -> Amanda
  -> Antônio
  -> Aline
  -> Augusto

Total encontrado: 5 nome(s).
===========================================

--- Bônus: usando Method Reference ---
  -> Ana
  -> Amanda
  -> Antônio
  -> Aline
  -> Augusto
```

---

##  Explicação do fluxo Lambda

```java
// 1. Interface funcional própria instanciada com Lambda
FiltroNome filtroPorA = nome -> nome.startsWith("A");

// 2. Stream filtra cada elemento chamando nosso método testar()
List<String> resultado = nomes.stream()
        .filter(nome -> filtroPorA.testar(nome))
        .collect(Collectors.toList());
```

A Lambda `nome -> nome.startsWith("A")` implementa diretamente
o método `boolean testar(String nome)` da interface `FiltroNome`,
sem precisar de uma classe concreta.
