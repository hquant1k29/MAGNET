public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        sb.append(String.format("%02X ", bytes[i] & 0xFF));
			
    
		}
    return sb.toString();
		

	}


}