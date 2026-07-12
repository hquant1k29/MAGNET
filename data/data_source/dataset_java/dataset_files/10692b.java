public class GPTCloneBench  {

public static String toHexString(byte [] bytes) {
	
         if (bytes == null) {
		
           return null;
			
       
		}
   return javax.xml.bind.DatatypeConverter.printHexBinary(bytes);
		

	}


}