public class GPTCloneBench  {

public static String startOz (String str)  {
	
    String result = "";
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        if (i == 0 && str.charAt(i) == 'o' || i == 1 && str.charAt(i) == 'z')  {
			
            result += str.charAt(i);
				
        
			}
    
		}
    return result;
		

	}


}