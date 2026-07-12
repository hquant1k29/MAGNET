public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    StringBuilder hexString = new StringBuilder ();
		
    for (int i = 0;
		
    i < bytes.length;
		 i ++)  {
		
        int b = 0xFF & bytes [i];
			
        String hex = String.format ("%02X ", b);
			
        hexString.append (hex);
			
    
		}
    return hexString.toString ();
		

	}


}