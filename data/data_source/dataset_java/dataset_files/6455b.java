public class GPTCloneBench  {

public static String startOz(String str)  {
	
    if (str.startsWith("oz"))  {
		
        return "oz";
			
    
		} else if (str.startsWith("o"))  {
		
        return "o";
			
    
		} else if (str.length() > 1 && str.charAt(1) == 'z')  {
		
        return "z";
			
    
		}
    return "";
		

	}


}