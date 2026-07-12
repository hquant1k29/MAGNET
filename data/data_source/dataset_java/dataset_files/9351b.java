public class GPTCloneBench  {

 public static String toHexString (byte [] bytes)  {
	
        if (bytes == null)  {
		
            return null;
			
        
		}
        StringBuilder sb = new StringBuilder ();
		
        for (int iter = 0;
		 iter < bytes.length;
		 iter ++)  {
		
            byte high = (byte) ((bytes [iter] & 0xf0)>> 4);
			
            byte low = (byte) (bytes [iter] & 0x0f);
			
           
            sb.append (Integer.toHexString (high));
			
            sb.append (Integer.toHexString (low));
			
        
		}
        return sb.toString ();
		

	}


}