public class GPTCloneBench  {

public String startOz(String str) {
	
    if (str.length()<1)  {
		
           return new String("");
			
    
		}
    else if (str.charAt(0) == 'o' && str.length()>1 && str.charAt(1) == 'z')   {
		
            return new String("oz");
			
    
		} 
    else if (str.charAt(0) == 'o')   {
		
            return new String("o");
			
    
		}
    else if (str.length()>1 && str.charAt(1) == 'z')   {
		
            return new String("z");
			
    
		}
    return new String("");
		

	}


}