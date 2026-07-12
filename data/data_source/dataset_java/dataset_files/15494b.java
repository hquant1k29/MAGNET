public class GPTCloneBench  {

public static String toHexString(byte [] bytes)  {
	
       if (bytes == null) {
		
           return null;
			
       
		}
   return org.apache.commons.codec.binary.Hex.encodeHexString(bytes);
		

	}


}