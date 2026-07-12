public class GPTCloneBench  {

 public static String join(String delimiter, String... inStr)  {
	
    String result = "";
		
    for(int i = 0;
		 i < inStr.length;
		 i++)  {
		
        if(i > 0)  {
			
            nextString = delimiter + inStr[i];
				
        
			} else  {
			
            nextString = inStr[i];
				
        
			}
        result = result + nextString;
			
    
		}
    return result;
		

	}


}