public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    StringBuilder hexString = new StringBuilder();
		
    for (int i = 0;
		 i < bytes.length;
		 i ++)  {
		
        hexString.append(Integer.toHexString(0xFF & bytes[i]));
			
    
		}
    return hexString.toString();
		

	}


}