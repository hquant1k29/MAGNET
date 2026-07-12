public class GPTCloneBench  {

public static String toHexString(byte [] bytes) {
	
       if (bytes == null) {
		
           return null;
			
       
		}
    return Hex.encodeHexString(bytes);
		

	}


}