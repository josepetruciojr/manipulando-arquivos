# 📂 Java File Handling Study

## 📌 Overview

Este projeto demonstra a aplicação prática de conceitos de **manipulação de arquivos em Java**, abordando leitura, escrita e gerenciamento de diretórios com foco em boas práticas e desempenho.

Desenvolvido como parte da evolução nos estudos com o Professor Nélio Alves, referência no ensino de Java orientado ao mercado.

---

## 🎯 Objectives

- Implementar leitura de arquivos texto e CSV  
- Aplicar escrita de dados em arquivos  
- Utilizar tratamento de exceções (`IOException`)  
- Trabalhar com diretórios e estrutura de arquivos  
- Aplicar boas práticas como `try-with-resources`  

---

## 🛠️ Tech Stack

- **Java (JDK 8+)**
- **Maven**
- **IntelliJ IDEA**

---

## 📚 Key Concepts Covered

### File Handling
- `File`
- `Scanner`
- `FileReader` / `BufferedReader`
- `FileWriter` / `BufferedWriter`

### Exception Handling
- `try-catch-finally`
- `try-with-resources`

### Directory Management
- Listagem de arquivos e diretórios  
- Criação de pastas  
- Manipulação de caminhos  

---

## 💡 Implementation Highlights

### Efficient File Reading
```java
try (BufferedReader br = new BufferedReader(new FileReader(path))) {
    String line;
    while ((line = br.readLine()) != null) {
        System.out.println(line);
    }
}
```

---

### File Writing
```java
try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
    for (String line : lines) {
        bw.write(line);
        bw.newLine();
    }
}
```

---

### Directory Handling
```java
File path = new File(strPath);

File[] folders = path.listFiles(File::isDirectory);
File[] files = path.listFiles(File::isFile);
```

---

## 📊 Practical Exercise

### Scenario
Processar um arquivo `.csv` contendo itens vendidos e gerar um relatório consolidado.

### Input
```
TV LED,1290.99,1
Video Game Chair,350.50,3
```

### Output
```
TV LED,1290.99
Video Game Chair,1051.50
```

### Features Implemented
- Parsing de dados CSV  
- Cálculo de valores totais  
- Geração de arquivo de saída (`summary.csv`)  
- Criação automática de diretórios (`out/`)  

---

## 📈 Skills Demonstrated

- File I/O em Java  
- Manipulação de streams  
- Tratamento de exceções  
- Organização de código  
- Boas práticas modernas do Java  

---

## 🚀 Learning Progress

Este projeto representa um avanço sólido na base de desenvolvimento backend, consolidando conhecimentos essenciais que serão utilizados em:

- APIs REST com Spring Boot  
- Processamento de dados  
- Integração com bancos de dados  

---

## 📎 References

- Curso de Java - Professor Nélio Alves   

---
