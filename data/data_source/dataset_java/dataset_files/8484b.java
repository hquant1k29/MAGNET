public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        int high_byte = (int) ((bytes[i] & 0xF0) >> 4);
			
        int low_byte = (int) (bytes[i] & 0x0F);
			
        sb.append(nibble2char(high_byte));
			
        sb.append(nibble2char(low_byte));
			
    
		}
    return sb.toString();
		

	}


}