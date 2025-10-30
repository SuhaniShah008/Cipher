# Cipher Program (Java)

A simple Java program that performs **keyword-based encryption and decryption** using a substitution cipher.  
It reads text from a file, applies a cipher generated from a user-provided keyword, and can both **encrypt** and **decrypt** text.

---

## Overview

This program uses a **monoalphabetic substitution cipher**.  
A custom “mixed alphabet” is generated using a keyword — the keyword’s unique letters appear first, followed by the remaining unused letters of the alphabet.

Example:
```
Keyword: KEY
Mixed alphabet: K E Y A B C D F G H I J L M N O P Q R S T U V W X Z
```

When encrypting, each plaintext letter is replaced with the corresponding letter in the mixed alphabet.  
When decrypting, this process is reversed.

---

## How It Works

1. The program builds an **alphabet list** (`a–z`).  
2. The user provides a **keyword**, which is added first to the cipher alphabet.  
3. Remaining unused letters are appended to complete the 26-letter mapping.  
4. The user selects whether to:
   - **Encrypt (E)** a file’s content  
   - **Decrypt (D)** a file’s content  
5. The output is printed directly to the console.

---

## File Structure

```
Cipher.java
```

---

## How to Run

1. **Compile the Java file:**
   ```bash
   javac Cipher.java
   ```

2. **Run the program:**
   ```bash
   java Cipher
   ```

3. **Follow the prompts:**
   ```
   Enter a letter to: [E]ncrypt or [D]ecrypt or [Q]uit
   ```

4. **Provide your input:**
   - Type `E` to encrypt or `D` to decrypt.
   - Enter the text file name (must be in the same directory).
   - Enter your keyword for the cipher.

Example:
```
Enter a letter to: [E]ncrypt or [D]ecrypt or [Q]uit
E
Enter a text file
message.txt
Enter a word for encryption
key
```

---

## Example

### Input File (`message.txt`)
```
hello world
```

### Keyword
```
key
```

### Output
```
RIJJG VGPJD
```

---

## Error Handling

- If the file is not found, the program will print:
  ```
  File does not exist, try again
  ```
- Non-alphabetic characters (spaces, punctuation, etc.) are preserved as-is.

---

## Code Structure

| Method | Description |
|--------|--------------|
| `createUserArray(String keyword)` | Initializes the cipher alphabet using the keyword |
| `encryption(String phrase)` | Encrypts the input phrase |
| `decrypt(String phrase)` | Decrypts the input phrase |
| `fileReader(String filename)` | Reads and stores file content |
| `newLetter(String letter, ArrayList<String> mixedAlphabet)` | Checks if a letter has already been added |
| `addUserLetters()` & `addRemainingLetters()` | Build the mixed alphabet |
| `getDecryptedWord()` / `getOriginalChar()` | Maps characters during encryption/decryption |

---

## Example Interaction

```
Enter a letter to: [E]ncrypt or [D]ecrypt or [Q]uit
D
Enter a text file
encrypted.txt
Enter a word for encryption
key
hello world
```

---
