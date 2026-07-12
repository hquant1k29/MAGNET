public class GPTCloneBench  {

 public static String toHexString (byte [] bytes)  {
	
        if (bytes == null)  {
		
            return null;
			
        
		}
        StringBuilder sb = new StringBuilder ();
		
        for (int iter = 0;
		 iter < bytes.length;
		 iter ++)  {
		
            int high = (byte) ((bytes [iter] & 0xf0)>> 4);
			
            int low = (byte) (bytes [iter] & 0x0f);
			
           
            sb.append (String.valueOf(high));
			
            sb.append (String.valueOf(low));
			
        
		}
        return sb.toString ();
		

	}


}