package assignment3;

import java.util.ArrayList;

/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Ryan Nicholas
 * @version 10/29/2025
 */

public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

    
    
    /**
     * This encrypts a message using the Vigenere Cipher
     * 
     * @param plainText is the message to encrypt 
     * @param key is the key word/phrase used for encryption
     * @return We return the encrypted message or a error message if the text for key or plain text is out of range
     */
    public static String vigenereEncryption(String plainText, String key) {
    	plainText = plainText.toUpperCase();
    	key = key.toUpperCase();
    	
    	if (!isStringInBounds(plainText) || !isStringInBounds(key))
    	return "The selected string is not in bounds, Try again!";//Error if string is outside of bounds..//

    	
    	String encrypted = "";
    	int keyIndex = 0;
    	
    	for (int i = 0; i < plainText.length(); i++)
    	{
    		char p = plainText.charAt(i); //Gets the plain text char
    		char k = key.charAt(i % key.length()); //Just in case key is smaller then plainText, key will wrap around.
    		
    		int pIndex = ALPHABET64.indexOf(p);
    		int kIndex = ALPHABET64.indexOf(k);
    		
    		int eIndex = (pIndex + kIndex) %64; //Sets the enrypted index to the pindex + key index but have it wrap around if its above 64
    		encrypted += ALPHABET64.charAt(eIndex); //Adds the encrypted letter to the string of encrypred
    		
    	}
    	return encrypted;
    	
    }

    // Vigenere Decryption
    /**
     * 
     * @param encryptedText text that was previously encrypted with this method
     * @param key key used for encryption/decryption
     * @return decrypted text
     */
    public static String vigenereDecryption(String encryptedText, String key) {
    	
    	encryptedText = encryptedText.toUpperCase();
    	key = key.toUpperCase();
    	
    	if (!isStringInBounds(encryptedText) || !isStringInBounds(key))
    	return "The selected string is not in bounds, Try again!";//Error if string is outside of bounds..//
    	
    	String decrypted = "";
    	
    	for (int i=0; i < encryptedText.length(); i++) //go through each letter in the encrypted text..
    	{
    		char e = encryptedText.charAt(i); //find letter at i in encrypted text
    		char k = key.charAt(i % key.length()); //find letter at i in encrypted text but have it wrap around if keys length is less then text length
    		
    		int eIndex = ALPHABET64.indexOf(e);
    		int kIndex = ALPHABET64.indexOf(k);
    		
    		int pIndex = ((eIndex - kIndex + 64) % 64); //Subtract the two while also wrapping around 64 if its larger.
    		decrypted += ALPHABET64.charAt(pIndex);

    	}
    	return decrypted;
    	
    }
    


    /**
     * This encrypts a message using the playfair Cipher
     * 
     * @param plainText is the message to encrypt 
     * @param key is the key word/phrase used for encryption
     * @return We return the encrypted message or a error message if the text for key or plain text is out of range
     */
    public static String playfairEncryption(String plainText, String key) {
        plainText = plainText.toUpperCase();
     	key = key.toUpperCase();
     	
    	if (!isStringInBounds(plainText) || !isStringInBounds(key))
    	return "The selected string is not in bounds, Try again!";
    	
    	char[][] matrix = buildPlayfairMatrix(key); //call method to build the matrix used for encryption
    	plainText = preparePlayfairText(plainText); //call method to add x at the end of plaintext if number of chars is uneven
    	
    	String encrypted = "";
    	
    	for (int i = 0; i < plainText.length(); i+= 2) //For loop to go by plaintext's text 2 at a time.
    	{
    		char a = plainText.charAt(i); //first char of pair
    		char b = plainText.charAt(i+1); // second char of pair
    		
    		int[] posA = findPosition(matrix, a); //finds row and col location of char A
    		int[] posB = findPosition(matrix, b); //finds row and col location of char B
    		
    		//Case 1: If the rows are the same, take right column (wrap around if required)
    		if (posA[0] == posB[0])
    		{
    			encrypted += matrix[posA[0]][(posA[1] + 1)%8];
    			encrypted += matrix[posB[0]][(posB[1] + 1)%8];
    		}
    		//Case 2: If columns are the same, move down a row
    		else if (posA[1] == posB[1])
    		{
    			encrypted += matrix[(posA[0] + 1)%8][posA[1]];
    			encrypted += matrix[(posB[0] + 1)%8][posB[1]];
    		}
    		//Case 3: Different rows + cols? Rectangle rule, swap cols
    		else
    		{
    			encrypted += matrix[posA[0]][posB[1]];
    			encrypted += matrix[posB[0]][posA[1]];
    		}
    	}
    	return encrypted;
    	
    	
    }

    //playfair Decryption
    /**
     * 
     * @param encryptedText text that was previously encrypted with this method
     * @param key key used for encryption/decryption
     * @return decrypted text
     */
    public static String playfairDecryption(String encryptedText, String key) {
    	encryptedText = encryptedText.toUpperCase();
    	key = key.toUpperCase();
    	if (!isStringInBounds(encryptedText) || !isStringInBounds(key))
    	return "The selected string is not in bounds, Try again!";
    	
    	//Recreate matrix using the key given..
    	char[][] matrix = buildPlayfairMatrix(key);
    	String decrypted = "";
    	//Decrypts texts in pairs
    	for(int i = 0; i < encryptedText.length(); i += 2)
    	{
    		char a = encryptedText.charAt(i);
    		char b = encryptedText.charAt(i+1);
    		
    		int[] posA = findPosition(matrix, a);
    		int[] posB = findPosition(matrix, b);
    		
    		//Case 1: if row is the same, shift col left (wrap if needed)
    		if (posA[0] == posB[0])
    		{
    			decrypted += matrix[posA[0]][(posA[1] - 1 + 8)%8];
    			decrypted += matrix[posB[0]][(posB[1] - 1 + 8)%8];
    		}
    		//Case 2: if col is same shift up (wrap if needed)
    		else if (posA[1] == posB[1])
    		{
    			decrypted += matrix[(posA[0] - 1 + 8)%8][posA[1]];
    			decrypted += matrix[(posB[0] - 1 + 8)%8][posB[1]];
    		}
    		//Case 3: Rectangle, swap cols back
    		else
    		{
    			decrypted += matrix[posA[0]][posB[1]];
    			decrypted += matrix[posB[0]][posA[1]];
    		}
    		
    		
    	}
    	//if there is a x at the end, remove it
    	if (decrypted.endsWith("X"))
    	{
    		decrypted = decrypted.substring(0 , decrypted.length()-1);
    	}
    	
    	return decrypted;
    }
    
    
    
    //---PLAYFAIR HELPING METHODS-------
    
    
    
    /**
     * Builds matrix for playfair cipher
     * 
     * @param key, take the key used for playfair and builds a matrix used for decoding/encoding
     * @return a 8x8 matrix used for encoding/decoding
     */
    private static char[][] buildPlayfairMatrix(String key)
    {
    	ArrayList<Character> used = new ArrayList<>(); //makes a arraylist for the chars of key to be added for later
    	
    	for (int i = 0; i < key.length(); i++)
    	{
    		char c = key.charAt(i);
    		if (!used.contains(c)) //if current array doesnt contain this letter add to array list
    		{
    			used.add(c);
    		}
    	}
    	
    	for (int i = 0; i < ALPHABET64.length(); i++) //for rest of chars in alphabet
    	{
    		char c = ALPHABET64.charAt(i); //assign chars in alphabet to char c
    		if (!used.contains(c)) //if char is not already in the array list, add it
    		{
    			used.add(c);
    		}
    	}
    	
    	char[][] matrix = new char[8][8]; //make the 8x8 array used for playfair
    	int index = 0; //set index that will be used for adding values to array to 0 so it can be increased later
    	for (int r = 0; r < 8; r++)
    	{
    		for (int c = 0; c < 8; c++)
    		{
    			matrix[r][c] = used.get(index++); //add char at the point to index at current position in row and col
    		}
    	}
    	return matrix;
    }
    /**
     * Add a X to the end if playfair text length is odd
     * @param plainText text needed to be ciphered and broke into pairs
     * @return plain text but with a X at the end if its odd
     */
    private static String preparePlayfairText(String plainText)
    {
    	if(plainText.length() % 2 != 0) //if text length is uneven...
    	{
    		plainText += "X"; //add X at the end of the text
    	}
    	return plainText;
    }
    /**
     * 
     * @param matrix takes the matrix used for playfair
     * @param ch takes the specific charecter we are evaluating in the matrix
     * @return returns the position in cols and rows as a array of the char in the matrix
     */
    private static int[] findPosition(char [][] matrix, char ch)
    {
    	int[] pos = new int[2]; //first will be row and second will be column
    	for (int r = 0; r < 8; r++)
    	{
    		for (int c = 0; c < 8; c++)
    		{
    			if (matrix[r][c] == ch) //go through all rows and columns on matrix to find the char looking for
    			{
    				pos[0] = r; //sets row index
    				pos[1] = c; //sets column index
    				return pos;
    			}
    		}
    	}
    	return null; //default that shouldnt have to be used unless input is wrong.
    	
    }


 /**
  * Caesar Cipher Encryption
  * 
  * @param plainText, text that needs to be encrypted
  * @param key, number that text will be shifted by
  * @return returns new encrypted text that is plaintext shifted by key
  */
    public static String caesarEncryption(String plainText, int key) 
    {
    	plainText = plainText.toUpperCase();
    	if (!isStringInBounds(plainText))
    	return "The selected string is not in bounds, Try again!";
    	
    	String encrypted = "";
    	//shift chars by the position of key
    	for(int i = 0; i < plainText.length(); i++)
    	{
    		char p = plainText.charAt(i);
    		int pIndex = ALPHABET64.indexOf(p); //index of plainText char
    		int eIndex = (pIndex + key) % 64; //Shift to right by key then wrap around if needed
    		encrypted += ALPHABET64.charAt(eIndex);
    	}
    	return encrypted;
    	
    }

    // Caesar Decryption
    /**
     * 
     * @param encryptedText, text that was previously encrypted
     * @param key, number that once decrypted text was shifted by
     * @return, decrypted text that is unshifted
     */
    public static String caesarDecryption(String encryptedText, int key) 
    {
    	encryptedText = encryptedText.toUpperCase();
    	if (!isStringInBounds(encryptedText))
    	return "The selected string is not in bounds, Try again!";
    	
    	String decrypted = "";
    	
    	for(int i = 0; i < encryptedText.length(); i++)
    	{
    		char e = encryptedText.charAt(i);
    		int eIndex = ALPHABET64.indexOf(e);
    		int pIndex = (eIndex - key + 64) % 64;
    		decrypted += ALPHABET64.charAt(pIndex);
    	}
    	return decrypted;
    }    

}