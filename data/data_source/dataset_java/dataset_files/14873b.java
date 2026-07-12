public class GPTCloneBench  {

public static String toHexString (byte bytes [])  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuilder builder = new StringBuilder ();
		
    for (byte b : bytes)  {
		
        builder.append(String.format("%02x", b));
			
    
		}
    return builder.toString ();
		

	}


}