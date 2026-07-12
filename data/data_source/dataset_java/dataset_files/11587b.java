public class GPTCloneBench  {

private static String decrypt(String s)  {
	
    StringBuilder decrypted = new StringBuilder();
		
    for (String value : s.split("#"))  {
		
        decrypted.append((char) ('a' + Integer.parseInt(value) - 1));
			
    
		}
    return decrypted.toString();
		

	}


}