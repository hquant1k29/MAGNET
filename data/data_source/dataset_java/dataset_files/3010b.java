public class GPTCloneBench  {

 public static String toHexString(byte[] bytes) {
	
        StringBuilder hexString = new StringBuilder();
		
        for (int i = 0;
		 i < bytes.length;
		 i++) {
		
            int charInt = bytes[i] & 0xFF;
			
            String hex = Integer.toString(charInt, 16);
			
            if (hex.length()==1) {
			
                hexString.append('0');
				
            
			}
            hexString.append(hex);
			
        
		}
        return hexString.toString();
		

	}


}