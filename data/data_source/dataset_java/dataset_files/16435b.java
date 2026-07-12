public class GPTCloneBench  {

 private static String decrypt(String s)  {
	
    String[] parts = s.split("#");
		
    StringBuilder decrypted = new StringBuilder();
		
    for(String part : parts)  {
		
        decrypted.append((char) (Integer.valueOf(part) + 96));
			
    
		}
    return decrypted.toString();
		

	}


}