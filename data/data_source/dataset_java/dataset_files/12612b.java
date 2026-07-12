public class GPTCloneBench  {

public static String toHexString(byte [] bytes) {
	
       if (bytes == null) {
		
           return null;
			
       
		}
   return new BigInteger(1, bytes).toString(16);
		

	}


}