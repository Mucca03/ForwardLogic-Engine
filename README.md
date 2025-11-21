# 🔍 Forward Chaining Inference Engine
**Rule-Based Expert System in Java (Swing GUI)**  

![Java](https://img.shields.io/badge/Java-8%2B-red?logo=java&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-blue)
![License](https://img.shields.io/badge/License-MIT-green)
![Status](https://img.shields.io/badge/Status-Active-success)

---

## 🧠 About the Project

This project is a rule-based expert system that implements **forward chaining** using a custom **inference engine** and an **inference graph** that maps conditions to conclusions.

It was created to provide a clear, visual, and fully functional implementation of a rule-based expert system using forward chaining.
And provides a **graphical user interface (GUI)** built using **Java Swing**, allowing users to:

- Create rules  
- Add hypotheses (conclusions)  
- Define conditions  
- Load/Select facts  
- Execute forward chaining  
- Visualize applied rules and inferred conclusions

---

## 🚀 Features

### 🔗 Forward Chaining Inference
- Custom implementation of a forward chaining engine.
- Automatic rule firing based on user-selected facts.
- Dynamic memory that grows as new conclusions are inferred.

### 📜 Rule Management
- Add multiple conditions per rule.
- Add hypotheses (conclusions).
- The system automatically generates natural-language rules:

``` nginx
IF condition1 AND condition2 THEN conclusion
```

---

## 🖼️ Screenshots

### ▪ Main Window
<img src="assets/screen1.png" width="500">

### ▪ Rule Editor
<img src="assets/screen2.png" width="500">

### ▪ Inference Output
<img src="assets/screen3.png" width="500">

---

## 🔧 How It Works

1. The user loads a set of **rules**.  
2. The user selects **initial facts**.  
3. The engine:
   - Matches facts against rule conditions  
   - Fires rules whose conditions fully match  
   - Adds the conclusion to memory  
4. The process repeats until **no more rules can fire**.

---

## 📘 Examples (Folder: `/ejemplos`)

The ejemplos directory contains .txt files with sample rule sets showing how the system behaves.
Example (ejemplo_bebidas.txt):

``` nginx
SI EDAD_INVITADO<21 ENTONCES BEBIDA_ALCOHOLICA=NO
SI EDAD_INVITADO>=21 ENTONCES BEBIDA_ALCOHOLICA=SI
SI BEBIDA_ALCOHOLICA=SI Y TIPO_COMIDA=FORMAL ENTONCES BEBIDA=VINO
SI BEBIDA_ALCOHOLICA=SI Y INVITADO=JEFE ENTONCES BEBIDA=VINO
SI BEBIDA_ALCOHOLICA=SI Y INVITADO=VECINO ENTONCES BEBIDA=CERVEZA
SI INVITADO=JEFE Y DIA=VIERNES ENTONCES CENA=PESCADO
SI INVITADO=JEFE Y DIA=<>VIERNES ENTONCES CENA=CARNE
SI EDAD_INVITADO=<21 ENTONCES CENA=PIZZA
SI EDAD_INVITADO=>=21 ENTONCES CENA=PESCADO
SI BEBIDA_ALCOHOLICA=NO ENTONCES BEBIDA=GASEOSA
```
---

## 🛠️ Technologies Used

- **Java 8+**
- **Java Swing**
- **Collections Framework**
- **Custom inference engine**

---


## 📦 Installation & Run (How to Install)
### 1️⃣ Clone the repository

```sh
git clone https://github.com/Mucca03/ForwardLogic-Engine.git
cd ForwardLogic-Engine
```

### 2️⃣ Open in your IDE and compile and run

Import as a Java project.

Run the main class from the GUI project (usually InterfazProy.java).
