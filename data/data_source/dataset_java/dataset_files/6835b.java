public class GPTCloneBench  {

public static String startOz(String str)  {
	
    if(str.substring(0, str.length()).toLowerCase().equals("oz"))  {
		
        return "oz";
			
    
		} else if (str.substring(0, str.length()).toLowerCase().equals("z"))  {
		
        return "z";
			
    
		} else if (str.substring(0, str.length()).toLowerCase().equals("o"))  {
		
        return "o";
			
    
		}
    return "";
		

	}


}