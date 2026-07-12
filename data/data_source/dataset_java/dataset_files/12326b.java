public class GPTCloneBench  {

 public static String decrypt(final String msg)  {
	
    Pattern pattern = Pattern.compile("(\\d(\\d#)?)");
		
    Matcher matcher = pattern.matcher(msg);
		
    StringBuilder decryptedMessage = new StringBuilder();
		
    while (matcher.find())  {
		
        String matchedString = matcher.group(0);
			
        String substring;
			
        if (matchedString.length() == 3)  {
			
            substring = matchedString.substring(0,2);
				
        
			} else  {
			
            substring = matchedString.substring(0,1);
				
        
			}
        char decryptionChar = (char) (Integer.parseInt(substring) + 'a' - 1);
			
        decryptedMessage.append(decryptionChar);
			
    
		}
    return decryptedMessage.toString();
		

	}


}