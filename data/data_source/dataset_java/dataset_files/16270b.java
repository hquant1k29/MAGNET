public class GPTCloneBench  {

public static String toHexString(byte [] bytes) {
	
       if (bytes == null) {
		
           return null;
			
       
		}
    return com.google.common.io.BaseEncoding.base16().encode(bytes);
		

	}


}