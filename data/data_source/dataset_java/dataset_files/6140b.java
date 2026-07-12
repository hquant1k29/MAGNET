public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
    StringBuilder hexString = new StringBuilder();
		
    int length = bytes.length;
		
    for (int i = 0;
		 i < length;
		 i++)  {
		
        String hexStr = Integer.toHexString(bytes[i] & 0xFF);
			
        if (hexStr.length() == 1)  {
			
            hexString.append("0");
				
        
			}
        hexString.append(hexStr);
			
    
		}
    return hexString.toString();
		

	}


}