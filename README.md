# Caesar Cipher in Java

A simple yet powerful Caesar cipher tool for encrypting/decrypting messages. Features include:
- Basic encryption/decryption with shift keys.
- Brute-force cracking (tries all 26 shifts).
- Frequency analysis to guess the key (assumes English text).
- Command-line flags for quick use (e.g., `-e "text" 3`).

## How to Run
1. Compile: `javac CaesarCipher.java`
2. Run: `java CaesarCipher` (interactive) or `java CaesarCipher -b "encrypted text"` (brute-force).

## Example
- Encrypt: `java CaesarCipher -e "Hello World" 3` → `Khoor Zruog`

Built with help from Grok (xAI) during a coding session. Feel free to fork and improve!

## License
MIT License (or whatever you prefer—keeps it open).