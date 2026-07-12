public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
        StringBuilder hexString = new StringBuilder();
		
        for (byte b : bytes)  {
		
            int val = 0xFF & b;
			
            String hex = Integer.toHexString(val);
			
            if (hex.length() == 1) hexString.append('0');
			
            hexString.append(hex);
			
        
		}
        return hexString.toString();
		

	}


}