public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    StringBuilder hexString = new StringBuilder ();
		
    for (byte b: bytes)  {
		
        hexString.append (Character.forDigit((b >> 4) & 0xF, 16));
			
        hexString.append (Character.forDigit((b & 0xF), 16));
			
    
		}
    return hexString.toString ();
		

	}


}