import java.util.Arrays;
import java.util.Scanner;

public class CaesarCipher {

public static String encrypt(String text, int shift) {
    StringBuilder result = new StringBuilder();
    int effectiveShift = ((shift % 26) + 26) % 26; // Normalize to 0-25

    for (char character : text.toCharArray()) {
        if (Character.isLetter(character)) {
            char base = Character.isLowerCase(character) ? 'a' : 'A';
            char shifted = (char) ((character - base + effectiveShift) % 26 + base);
            result.append(shifted);
        } else {
            result.append(character);
        }
    }
    return result.toString();
}

public static String decrypt(String text, int shift) {
    return encrypt(text, 26 - ((shift % 26) + 26) % 26); // Negative shift equivalent
}

public static void bruteForce(String text) {
    System.out.println("Brute-force decryptions (shift 0-25):");
    for (int i = 0; i < 26; i++) {
        String dec = decrypt(text, i);
        System.out.println("Shift " + i + ": " + dec);
    }
}

public static int guessShift(String text) {
    int[] freq = new int[26];
    int totalLetters = 0;

    for (char c : text.toCharArray()) {
        if (Character.isLetter(c)) {
            int idx = Character.toLowerCase(c) - 'a';
            freq[idx]++;
            totalLetters++;
        }
    }

    if (totalLetters == 0) {
        return 0; // No letters, default shift
    }

    // Find most frequent letter index
    int maxFreq = 0;
    int mostCommon = 0;
    for (int i = 0; i < 26; i++) {
        if (freq[i] > maxFreq) {
            maxFreq = freq[i];
            mostCommon = i;
        }
    }

    // Shift so most common maps to 'e' (4)
    return (mostCommon - 4 + 26) % 26;
}

private static void usage() {
    System.out.println("Usage:");
    System.out.println("  java CaesarCipher -e \"text\" shift  (encrypt)");
    System.out.println("  java CaesarCipher -d \"text\" shift  (decrypt)");
    System.out.println("  java CaesarCipher -b \"encrypted\"   (brute-force)");
    System.out.println("  java CaesarCipher -f \"encrypted\"   (frequency guess)");
    System.out.println("  java CaesarCipher                    (interactive)");
    System.exit(1);
}

public static void main(String[] args) {
    if (args.length == 0) {
        // Interactive mode
        Scanner scanner = new Scanner(System.in);
        System.out.print("Mode (e=encrypt, d=decrypt, b=brute, f=frequency): ");
        String mode = scanner.nextLine().trim().toLowerCase();

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        switch (mode) {
            case "e", "d" -> {
                System.out.print("Enter shift (0-25): ");
                int shift = scanner.nextInt();
                if (mode.equals("e")) {
                    System.out.println("Encrypted: " + encrypt(text, shift));
                } else {
                    System.out.println("Decrypted: " + decrypt(text, shift));
                }
            }
            case "b" -> bruteForce(text);
            case "f" -> {
                int guessed = guessShift(text);
                System.out.println("Guessed shift: " + guessed);
                System.out.println("Decrypted: " + decrypt(text, guessed));
            }
            default -> {
                System.out.println("Invalid mode.");
                usage();
            }
        }
        scanner.close();
        return;
    }

    // Command-line mode
    String mode = args[0];
    if (!mode.equals("-e") && !mode.equals("-d") && !mode.equals("-b") && !mode.equals("-f")) {
        usage();
    }

    if (mode.equals("-b") || mode.equals("-f")) {
        if (args.length < 2) usage();
        String text = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        if (mode.equals("-b")) {
            bruteForce(text);
        } else {
            int guessed = guessShift(text);
            System.out.println("Guessed shift: " + guessed);
            System.out.println("Decrypted: " + decrypt(text, guessed));
        }
    } else { // -e or -d
        if (args.length < 3) usage();
        String text = String.join(" ", Arrays.copyOfRange(args, 1, args.length - 1));
        try {
            int shift = Integer.parseInt(args[args.length - 1]);
            if (mode.equals("-e")) {
                System.out.println("Encrypted: " + encrypt(text, shift));
            } else {
                System.out.println("Decrypted: " + decrypt(text, shift));
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid shift: must be an integer.");
            usage();
        }
    }
}
}
