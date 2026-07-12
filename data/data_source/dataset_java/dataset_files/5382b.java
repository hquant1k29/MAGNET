public class GPTCloneBench  {

public static String toHexString (byte [] data)  {
	
    StringBuilder retStr = new StringBuilder();
		
    for (int i = 0;
		 i < data.length;
		 i++)  {
		
        String hexStr = Integer.toHexString(0xFF & data[i]);
			
        if (hexStr.length() == 1)  {
			
            retStr.append('0');
				
        
			}
        retStr.append(hexStr);
			
    
		}
    return retStr.toString();
		 

	}


}