public class GPTCloneBench  {

 public String startOz(String str)  {
	
    if (str == null || str.length() == 0)  {
		
        return "";
			
    
		}
    if (str.length() == 1 && str.charAt(0) == 'o')  {
		
        return "o";
			
    
		}
    if (str.length() > 1 && str.charAt(0) == 'o' && str.charAt(1) == 'z')  {
		
        return "oz";
			
    
		}
    if (str.charAt(1) == 'z')  {
		
        return "z";
			
    
		}
    return "";
		

	}


}