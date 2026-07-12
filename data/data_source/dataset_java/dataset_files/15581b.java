public class GPTCloneBench  {

 public String startOz(String str)  {
	
    StringBuilder result = new StringBuilder();
		
    if (str.startsWith("o"))  {
		
        result.append("o");
			
    
		}
    if (str.length() > 1 && str.charAt(1) == 'z')  {
		
        result.append("z");
			
    
		}
    return result.toString();
		

	}


}