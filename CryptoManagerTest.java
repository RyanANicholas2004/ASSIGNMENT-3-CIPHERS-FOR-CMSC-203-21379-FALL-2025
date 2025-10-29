package assignment3;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CryptoManagerTestStudent {
	//Testing input bounds
	@Test
	void testStringInBounds_Valid()
	{
		assertTrue(CryptoManager.isStringInBounds("I LIKE GAMES"));
	}
	@Test
	void testStringInBounds_InValid()
	{
		assertFalse(CryptoManager.isStringInBounds("i like games!~"));
	}
	
	//Testing Vigenere
	@Test
	void testVigenereEncryptDecrypt() {
        String plain = "MONDAY";
        String key = "TUE";
        
        String encrypted = CryptoManager.vigenereEncryption(plain, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        
        assertEquals(plain, decrypted, "Cipher failed: Decrypted text doesnt match original");
    }
	
	@Test
	void testVigenereOutOfRange()
	{
        String plain = "MONTGOMERY~";
        String key = "MNT~";
        String result =  CryptoManager.vigenereEncryption(plain, key);
        
        assertEquals("The selected string is not in bounds, Try again!", result, "Check Failed! Supposed to return error message");
	}
	
    @Test
    void testVigenereUppercaseConversion() {
        String plain = "hello";
        String key = "key"; 
        String encrypted = CryptoManager.vigenereEncryption(plain, key);
        String decrypted = CryptoManager.vigenereDecryption(encrypted, key);
        assertEquals("HELLO", decrypted);
    }
	//Testing Ceasar
	@Test
	void testCeasarEncryptDecrypt()
	{
		String plain = "PROFESSORDOCTOR";
		int key = 5;
		String encrypted = CryptoManager.caesarEncryption(plain, key);
	    String decrypted = CryptoManager.caesarDecryption(encrypted, key);
	    assertEquals(plain, decrypted, "Cipher failed: Decrypted text doesnt match original");
		
	}
	@Test
	void testCeasarOutofRange()
	{
		String plain = "MONTGOMERY~";
		int key = 5;
		String result = CryptoManager.caesarEncryption(plain, key);
	    assertEquals("The selected string is not in bounds, Try again!", result, "Check Failed! Supposed to return error message");
	}
	@Test
	void testCeasarUpperCaseConversion()
	{
		String plain = "montgomery";
		int key = 5;
		String encrypted = CryptoManager.caesarEncryption(plain, key);
	    String decrypted = CryptoManager.caesarDecryption(encrypted, key);
	    assertEquals("MONTGOMERY", decrypted, "Conversion Failed!");
		
	}
	
	//Testing Playfair
	@Test
	void testPlayfairEncryptDecrypt() {
	    String plain = "MEETYOU";
	    String key = "LEMON";
	    String encrypted = CryptoManager.playfairEncryption(plain, key);
	    String decrypted = CryptoManager.playfairDecryption(encrypted, key);
	    assertEquals(plain, decrypted);
	}
	
	@Test
	void testPlayfairOutofRange()
	{
		String plain = "MONTGOMERY~";
        String key = "MNT~";
        String result =  CryptoManager.playfairEncryption(plain, key);
        assertEquals("The selected string is not in bounds, Try again!", result, "Check Failed! Supposed to return error message");
	}
	@Test
	void testPlayfairUpperCaseConversion()
	{
		String plain = "We StRiKe aT NiGht";
		String key = "LeMoNS";
	    String encrypted = CryptoManager.playfairEncryption(plain, key);
	    String decrypted = CryptoManager.playfairDecryption(encrypted, key);
	    assertEquals("WE STRIKE AT NIGHT", decrypted);
		
	}

}


