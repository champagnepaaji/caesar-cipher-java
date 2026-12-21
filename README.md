# Caesar Cipher in Java

A Caesar cipher tool for encrypting/decrypting messages, with brute-force cracking (all 26 shifts) and frequency analysis to guess the key (assumes English text).

## How to Run

Requires JDK 17 or newer.

```bash
javac -d out src/CaesarCipher.java
java -cp out CaesarCipher            # interactive
java -cp out CaesarCipher -e "Hello World" 3   # encrypt -> Khoor Zruog
java -cp out CaesarCipher -d "Khoor Zruog" 3   # decrypt
java -cp out CaesarCipher -b "Khoor Zruog"     # brute-force all shifts
java -cp out CaesarCipher -f "Khoor Zruog"     # frequency-analysis guess
```

## Author

Mannat Singh — [GitHub](https://github.com/champagnepaaji) · [LinkedIn](https://www.linkedin.com/in/mannatsinghkohli/)
