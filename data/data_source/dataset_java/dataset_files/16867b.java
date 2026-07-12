public class GPTCloneBench  {

public static String compressBad (String str)  {
	
    if (str == null || str.isEmpty()) return str;
		
    StringBuffer output = new StringBuffer();
		
    int total = 0;
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        total++;
			
        if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1))  {
			
            output.append(str.charAt(i)).append(total);
				
            total = 0;
				
        
			}
    
		}
    return output.toString();
		

	}


}