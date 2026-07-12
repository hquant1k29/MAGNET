public class GPTCloneBench  {

public static String startOz (String str)  {
	
    if (str.indexOf("oz") == 0)  {
		
        return "oz";
			
    
		} else if (str.indexOf("z") == 1)  {
		
        return "z";
			
    
		} else if (str.indexOf("o") == 0)  {
		
        return "o";
			
    
		}
    return "";
		

	}


}