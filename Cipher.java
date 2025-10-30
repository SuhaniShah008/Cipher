import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class Cipher {
    
    //
    private static ArrayList<String> encryptionArray;
    //Array list containing the new arranged alphabet for ciphering
    private static ArrayList<String> mixedAlphabet = new ArrayList<>();
    //Array list containing all the letters in the alphabet 
    private static ArrayList<String> alphabet = new ArrayList<>();
    //String containing the file that the user decided to read
    private static String wordFiles;
    //String containing the word that the user wants to cipher 
    private static String userWord;

    //Iterates through mixedAlphabet to add the same words into new encryptionArray
    private static void createUserArray(ArrayList<String> mixedAlphabet) {
        encryptionArray = new ArrayList<>();
        for (String letter : mixedAlphabet) {
            encryptionArray.add(letter);
        }
    }
    
    //Adds user's word into the mixed alphabet array list 
    private static void addUserLetters(String keyword, ArrayList<String> mixedAlphabet) {
        for (int i = 0; i < keyword.length(); i++) {
            String letter = keyword.substring(i, i + 1);
            if (newLetter(letter, mixedAlphabet)) {
                mixedAlphabet.add(letter);
            }
        }
    }
    //Adds the remaining letters after user letter is completed
    private static void addRemainingLetters(ArrayList<String> alphabet, ArrayList<String> mixedAlphabet) {
        for (String letter : alphabet) {
            //Checks if the letter is a new letter not been used before in users word
            if (newLetter(letter, mixedAlphabet)) {
                mixedAlphabet.add(letter);
            }
        }
    }
    
    //Checks if letter has been added in mixedAlphabet 
    private static boolean newLetter(String letter, ArrayList<String> mixedAlphabet) {
        for (String existingLetter : mixedAlphabet) {
          if(existingLetter.equals(letter)) {
                return false;
            }
        }
        return true;
    }
    
    
    //Iterates through wordFiles and 
    public static String encryption(String phrase) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < phrase.length(); i++) {
            String currentChar = phrase.substring(i, i + 1);
            if (!isNonLetter(currentChar)) {
                String substitutedChar = getDecryptedWord(currentChar);
                result.append(substitutedChar.toUpperCase());
            } else {
                result.append(currentChar); // keep punctuation
            }
        }
        return result.toString();
    }
    
    //decrypts the word
    public static String decrypt(String phrase) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < phrase.length(); i++) {
            String currentChar = phrase.substring(i, i + 1);
            if (!isNonLetter(currentChar)) {
                String originalChar = getOriginalChar(currentChar);
                result.append(originalChar);
            } else {
                result.append(currentChar); // keep spces
            }
        }
        return result.toString();
    }
    //gets the original character before

    private static String getOriginalChar(String c) {
        int index = encryptionArray.indexOf(c.toLowerCase());
        if (index != -1) {
            return "abcdefghijklmnopqrstuvwxyz".substring(index, index + 1); 
        }
        return c; 
    }
    
    
    //checks if it is a letter
    private static boolean isNonLetter(String c) {
        return !("abcdefghijklmnopqrstuvwxyz".contains(c));
    }
    
    //this gets the index uses it for next method
    private static String getDecryptedWord(String c) {
        int index = "abcdefghijklmnopqrstuvwxyz".indexOf(c);
        return encryptionArray.get(index); 
    }
    

public static void fileReader(String filename) {
    StringBuilder fileContent = new StringBuilder(); // to hold entire file content
    
    try {
        Scanner scanner = new Scanner(new FileReader(filename));
        
        while (scanner.hasNextLine()) {
            fileContent.append(scanner.nextLine());
            fileContent.append("\n"); 
        }

        wordFiles = fileContent.toString(); // store the entire file content
        scanner.close();
    } catch (FileNotFoundException e) {
        System.out.print("File does not exist, try again");
        
        
    }
}

    //addded this so we would not have to do it in the main method
    public static void createUserArray(String keyword) {
        

        // make the alphabet cause idk why other didnt work
        for (char letter = 'a'; letter <= 'z'; letter++) {
            alphabet.add(String.valueOf(letter));
        }
        //calls all the methods

        addUserLetters(keyword, mixedAlphabet);
        addRemainingLetters(alphabet, mixedAlphabet);
        createUserArray(mixedAlphabet);
    }
    

    public static void main(String[] args) {
        int counter=0;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a letter to: [E]ncrypt or [D]ecrypt or [Q]uit");
        String userInput= sc.nextLine();
    switch (userInput) {
      case "E":
        System.out.println("Enter a text file");
        String fileInput = sc.next();
        fileReader(fileInput);
        System.out.println("Enter a word for encryption");
        userWord= sc.next();
        createUserArray(userWord);
        String encryptedPhrase = encryption(wordFiles);
        System.out.println(encryptedPhrase);
        break;
      case "D":
        System.out.println("Enter a text file");
        fileInput = sc.next();;
        fileReader(fileInput);
        System.out.println("Enter a word for encryption");
        userWord= sc.next();
        createUserArray(userWord);
        String originalPhrase = decrypt(wordFiles);
        System.out.println(originalPhrase);
        break;
      case "Q":
        System.out.println("You did not play our cipher. Adios.");
        System.exit(0);
        }
    }
}