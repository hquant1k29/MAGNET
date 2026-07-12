public class GPTCloneBench  {

 public static String myTrim(String input, String list) 
 {
	
    char[] s = input.toCharArray();
		
    char[] t = list.toCharArray();
		
    String result = "";
		
    for (int i=0;
		i<s.length;
		i++)  {
		
        boolean flag = true;
			
        for (int j=0;
			j<t.length;
			j++)  {
			
            if (s[i] == t[j])
             {
				
                flag = false;
					
                break;
					
            
				}
        
			}
        if (flag)  {
			 
            result +=s[i];
				
        
			}
    
		}
    return result;
		

	}


}