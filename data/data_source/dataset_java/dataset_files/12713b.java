public class GPTCloneBench  {

public static String toHexString(byte [] bytes) {
	
       if (bytes == null) {
		
           return null;
			
       
		}
    return org.bouncycastle.util.encoders.Hex.toHexString(bytes);
		

	}


}