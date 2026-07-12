public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
    Formatter formatter = new Formatter();
		
    for (byte b : bytes)  {
		
        formatter.format("%02x", b);
			
    
		}
    String result = formatter.toString();
		
    formatter.close();
		
    return result;
		

	}


}