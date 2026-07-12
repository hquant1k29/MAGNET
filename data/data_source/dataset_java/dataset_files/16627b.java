public class GPTCloneBench  {

 public static String longestSequenceOfChar(String str)  {
	
    int maxLen = 0;
		
    String result = "";
		
    String temp = "";
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        char cur = str.charAt(i);
			
        if (temp.length() > 0 && cur != temp.charAt(temp.length() - 1))  {
			
            if (temp.length() > maxLen)  {
				
                maxLen = temp.length();
					
                result = temp;
					
            
				}
            temp = cur + "";
				
        
			} else  {
			
            temp += cur;
				
        
			}
    
		}
    if (temp.length() > maxLen)  {
		
        result = temp;
			
    
		}
    return result;
		

	}


}