public class GPTCloneBench  {

public static String startOz (String str)  {
	
    if (str.matches("^oz.*"))  {
		
        return "oz";
			
    
		} else if (str.matches("^.z.*"))  {
		
        return "z";
			
    
		} else if (str.matches("^o.*"))  {
		
        return "o";
			
    
		}
    return "";
		

	}


}