public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    StringBuilder resultString = new StringBuilder ();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        String hex = Integer.toHexString (0xFF & bytes [i]);
			
        if (hex.length () == 1)  {
			
            resultString.append ('0');
				
        
			}
        resultString.append (hex);
			
    
		}
    return resultString.toString ();
		

	}


}