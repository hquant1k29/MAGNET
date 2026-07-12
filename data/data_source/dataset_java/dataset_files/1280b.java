public class GPTCloneBench  {

public static String byteToHexString(byte[] bytes)  {
	
    StringBuilder hexValue = new StringBuilder();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        String hex = Integer.toHexString(0xFF & bytes[i]);
			
        if (hex.length() == 1)  {
			
            hexValue.append('0');
				
        
			}
        hexValue.append(hex);
			
    
		}
    return hexValue.toString();
		

	}


}