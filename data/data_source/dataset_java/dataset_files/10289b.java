public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    String hexString = "";
		
    for (byte b: bytes)  {
		
        hexString += String.format("%02X", b);
			
    
		}
    return hexString;
		

	}


}