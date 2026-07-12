public class GPTCloneBench  {

private static String decrypt(String s)  {
	
    StringBuilder decrypted = new StringBuilder();
		
    String[] arr = s.split("#");
		
    for (String anArr : arr)  {
		
        decrypted.append((char) (Integer.parseInt(anArr) + 96));
			
    
		}
    return decrypted.toString();
		

	}


}