public class GPTCloneBench  {

public static String compressBad (String str)  {
	
    if (str == null || str.isEmpty()) return "";
		
    StringBuilder sb = new StringBuilder();
		
    char[] chars = str.toCharArray();
		
    int count = 1;
		
    for (int i = 1;
		 i < chars.length;
		 i++)  {
		
        if (chars[i] != chars[i - 1])  {
			
            sb.append(chars[i - 1]).append(count);
				
            count = 1;
				
        
			} else  {
			
            count++;
				
        
			}
    
		}
    sb.append(chars[chars.length - 1]).append(count);
		
    return sb.toString();
		

	}


}