public class GPTCloneBench  {

 public static String join(String delimiter, String... inStr)  {
	
    StringBuilder stringBuilder = new StringBuilder(inStr[0]);
		
    for(int i = 1;
		 i < inStr.length;
		 i++)  {
		
        stringBuilder.append(delimiter).append(inStr[i]);
			
    
		}
    return stringBuilder.toString();
		

	}


}