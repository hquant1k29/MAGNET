public class GPTCloneBench  {

public static String decrypt (final String msg)  {
	
    return new StringBuilder () {
		
         {
			
            Matcher m = Pattern.compile("((\\d\\d)(#)|(\\d))").matcher (msg);
				
            while (m.find()) append((char)(Integer.parseInt(m.group( m.group(2) == null ? 1:2)) + 'a' - 1));
				
        
			}
    
		}.toString();
		

	}


}