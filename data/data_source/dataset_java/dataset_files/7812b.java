public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        int msb = (int) bytes[i] & 0xF0;
			
        int lsb = (int) bytes[i] & 0x0F;
			
        sb.append(nibble2char(msb));
			
        sb.append(nibble2char(lsb));
			
    
		}
    return sb.toString();
		

	}


}