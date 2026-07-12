public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    StringBuilder hexString = new StringBuilder ();
		
    for (byte b: bytes)  {
		
        hexString.append (String.format ("%02X", b));
			
    
		}
    return hexString.toString ();
		

	}


}