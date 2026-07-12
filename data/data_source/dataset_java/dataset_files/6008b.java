public class GPTCloneBench  {

public static String toHexString (byte [] bytes)  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuffer sb = new StringBuffer ();
		
    for (byte b : bytes)  {
		
        byte high = (byte) ((b & 0xF0) >> 4);
			 
        byte low = (byte) (b & 0x0F);
			 
        sb.append (nibble2char (high));
			
        sb.append (nibble2char (low));
			
    
		}
    return sb.toString ();
		 

	}


}