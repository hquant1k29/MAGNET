public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuilder result = new StringBuilder();
		
    for (byte b : bytes)
     {
		
        result.append(String.format("%02X", b));
			
    
		}
    return result.toString();
		

	}


}