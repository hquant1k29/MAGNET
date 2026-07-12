public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuffer sb = new StringBuffer();
		
    for (int i = 0;
		 i < bytes.length;
		 i++)  {
		
        sb.append(Integer.toHexString(((int) bytes[i] & 0xff) | 0x100).substring(1, 3));
			
    
		}
    return sb.toString();
		

	}


}