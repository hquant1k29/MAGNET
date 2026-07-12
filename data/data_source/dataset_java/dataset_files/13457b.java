public class GPTCloneBench  {

 public String startOz(String str)  {
	
    if (str == null)  {
		
        return "";
			
    
		}
    if (str.length() < 1)  {
		
        return "";
			
    
		}
    String output = "";
		
    if (str.charAt(0) == 'o')  {
		
        output += 'o';
			
    
		}
    if (str.length() > 1 && str.charAt(1) == 'z')  {
		
        output += 'z';
			
    
		}
    return output;
		

	}


}