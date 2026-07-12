public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
    String hexDigits = "0123456789abcdef";
		
    StringBuilder sb = new StringBuilder(bytes.length * 2);
		
    for (byte b : bytes)  {
		
        sb.append(hexDigits.charAt((b & 0xF0) >> 4));
			
        sb.append(hexDigits.charAt(b & 0x0F));
			
    
		}
    return sb.toString();
		

	}


}