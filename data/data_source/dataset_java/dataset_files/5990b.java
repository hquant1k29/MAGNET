public class GPTCloneBench  {

public static String myTrim (String str, String list)  {
	
    String result = "";
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        boolean flag = true;
			
        for (int k = 0;
			 k < list.length();
			 k++)  {
			
            if (str.charAt(i) == list.charAt(k))  {
				
                flag = false;
					
                break;
					
            
				}   
        
			}
        if(flag)
            result += str.charAt(i);
			
    
		}
    return result;
		

	}


}