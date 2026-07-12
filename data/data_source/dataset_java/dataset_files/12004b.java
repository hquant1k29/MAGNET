public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
       if (bytes == null) {
		
           return null;
			
       
		}
    String hex = "";
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        hex += String.format("%02X", bytes[i]);
			
    
		}
    return hex;
		

	}

}