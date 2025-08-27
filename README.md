# 📦 Packer-Unpacker (Java Project)

This project is a **file packing and unpacking utility** written in Java.  
It allows users to **combine multiple files into a single packed file** and later **restore them back** to their original form.  

---

## 🚀 Features
- ✅ Pack multiple files into one archive file.  
- ✅ Unpack archive file to recover original files.  
- ✅ Works with both text and binary files.  
- ✅ Simple, modular Java code (separated logic and driver classes).  

---

## 📂 Project Structure
Packer-Unpacker/
│── MarvellousPacker.java # Core packing logic
│── MarvellousUnpacker.java # Core unpacking logic
│── program468.java # Driver program to perform packing
│── program478.java # Driver program to perform unpacking


---

## ⚙️ How It Works
- **Packing (`program468`)**  
  - Reads list of input files from user.  
  - Passes them to `MarvellousPacker`.  
  - Creates a single archive file (e.g., `PackedData.pak`).  

- **Unpacking (`program478`)**  
  - Takes the archive file.  
  - Calls `MarvellousUnpacker`.  
  - Extracts original files with their names and sizes.  

---

## 🖥️ Requirements
- Java JDK 8 or later  
- Any Java IDE (IntelliJ, Eclipse, VS Code) or terminal with `javac`  

---

## ▶️ Usage

### 1. Compile all files
``bash
javac MarvellousPacker.java MarvellousUnpacker.java program468.java program478.java

### 2. Run packing
java program468

### 3.  Run unpacking
java program478

Now, in the same directory where the program is running create a directory with any name also create some text files so that we can perform packing and unpacking operations. 


---

⚡ This README now clearly shows **logic + driver files** and how to run them.  

