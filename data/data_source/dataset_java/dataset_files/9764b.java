public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    StringBuilder hexString = new StringBuilder ();
		
    for (int i = 0;
		 i < bytes.length;
		 i ++)  {
		
        hexString.append (String.format("%02X ", bytes[i]));
			
    
		}
    return hexString.toString ();
		

	}


}