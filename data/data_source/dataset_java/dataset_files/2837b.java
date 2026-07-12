public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        byte high_byte = (byte) ((bytes[i] & 0xf0) >> 4);
			
        byte low_byte = (byte) (bytes[i] & 0x0f);
			
        sb.append(nibble2char(high_byte));
			
        sb.append(nibble2char(low_byte));
			
    
		}
    return sb.toString();
		

	}


}