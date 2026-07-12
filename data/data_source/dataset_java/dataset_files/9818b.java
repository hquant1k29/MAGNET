public class GPTCloneBench  {

public String startOz (String inputString)  {
	
    int length = inputString.length();
		
   
    if (length < 1)  {
		
        return "";
			
    
		}
   
    if (length > 1 && inputString.charAt(0) == 'o' && inputString.charAt(1) == 'z')  {
		
        return "oz";
			
    
		}
   
    if (inputString.charAt(0) == 'o')  {
		
        return "o";
			
    
		}
   
    if (inputString.charAt(1) == 'z')  {
		
        return "z";
			
    
		}
   
    return "";
		

	}


}