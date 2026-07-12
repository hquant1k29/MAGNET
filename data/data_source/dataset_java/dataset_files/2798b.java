public class GPTCloneBench  {

public static String toHexString (byte bytes [])  {
	
    if (bytes == null)  {
		
        return null;
			
    
		}
    StringBuffer sb = new StringBuffer ();
		
    for (int iter = 0;
		 iter < bytes.length;
		 iter ++)  {
		
        byte high = (byte) ((bytes [iter] & 0xF0)>> 4);
			
        byte low = (byte) (bytes [iter] & 0x0F);
			
        sb.append (nibble2char (high));
			
        sb.append (nibble2char (low));
			
    
		}
    return sb.toString ();
		

	}


}