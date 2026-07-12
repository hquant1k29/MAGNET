public class GPTCloneBench  {

public String startOz (String str)  {
	
    int len = str.length ();
		
    if (len == 0)  {
		
        return "";
			
    
		} else if (len > 1 && str.charAt (0) == 'o' && str.charAt (1) == 'z')  {
		
        return "oz";
			
    
		} else if (str.charAt (0) == 'o')  {
		
        return "o";
			
    
		} else if (str.charAt (1) == 'z')  {
		
        return "z";
			
    
		} else  {
		
        return "";
			
    
		}

	}


}