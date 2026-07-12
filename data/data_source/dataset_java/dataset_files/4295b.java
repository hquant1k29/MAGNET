public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
    StringBuilder hexStr = new StringBuilder();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        String hex = Integer.toHexString(0xFF & bytes[i]);
			
        if (hex.length() == 1)  {
			
            hexStr.append('0');
				
        
			}
        hexStr.append(hex);
			
    
		}
    return hexStr.toString();
		

	}


}