package cifra;

public class cifra {
	
	public static final String alphabet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789áéíóúâêôã ,;._#*" + '"' + "-+";
	
	public static void main(String[] args) {
		 
		 String planText = "atacar";
		 String key = "sol";
		 
		 String cypherText = encrypt(planText, key);
		 System.out.println("Texto Claro: " + planText);
		 System.out.println("Chave: " + key);
		 System.out.println("======================");
		 System.out.println("Texto Encriptado: " + cypherText + "\n");
		 
		 String textoDecifrado = decrypt(cypherText, key);
		 System.out.println("Texto Encriptado: " + cypherText);
		 System.out.println("Chave: " + key);
		 System.out.println("======================");
		 System.out.println("Texto Decifrado: " + textoDecifrado);
		 
	}
	
	public static String normalizeText(String inputText) {
		return inputText.toUpperCase().replace(" ", "");
	}
	 
	 public static String encrypt(String planText, String key) {
		 String encryptedText = "";
		 int indexKey = 0;
		 String messageError = "";
		 
		 
		 for(int i = 0; i < planText.length(); i++) {
			 
			 char textChar = planText.charAt(i);
			 int indexText = alphabet.indexOf(textChar);
			 
			 if(indexText == -1) {
				 messageError = "Esse caractere: (" + textChar + ") não está no alfabeto selecionado! ";
				 throw new Error(messageError);
			 }
			 
			 char keyChar = key.charAt(indexKey);
			 int keyIndex = alphabet.indexOf(keyChar);
			 
			 
			 int newPosition = (indexText + keyIndex) % alphabet.length();
			 char newLetter = alphabet.charAt(newPosition);
			 encryptedText += newLetter;
			 
			 indexKey = (indexKey + 1) % key.length();
		 }
		 
		 return encryptedText;
		 
	 }
	 
	 public static String decrypt(String encryptedText, String key) {
		 String decryptedText = "";
		 int indexKey = 0;
		 String messageError = "";
		 
		 for(int i = 0; i < encryptedText.length(); i++) {
			 
			 char textChar = encryptedText.charAt(i);
			 int indexText = alphabet.indexOf(textChar);
			 
			 if(indexText == -1) {
				 messageError = "Esse caractere: (" + textChar + ") não está no alfabeto selecionado! ";
				 throw new Error(messageError);
			 }
			 
			 char keyChar = key.charAt(indexKey);
			 int keyIndex = alphabet.indexOf(keyChar);
			 
			 
			 int newPosition = (indexText - keyIndex + alphabet.length()) % alphabet.length();
			 char newLetter = alphabet.charAt(newPosition);
			 decryptedText += newLetter;
			 
			 indexKey = (indexKey + 1) % key.length();
		 }
		 
		 return decryptedText;
		 
	 }
	
}
