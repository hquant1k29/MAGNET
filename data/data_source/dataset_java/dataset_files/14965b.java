public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    if (one.length () == two.length ())  {
		
        char[] charsOne = one.toLowerCase().toCharArray();
			
        char[] charsTwo = two.toLowerCase().toCharArray();
			
        for (char c : charsOne)  {
			
            if (one.length() - one.replace(""+c, "").length() != two.length() - two.replace(""+c, "").length())  {
				
                return false;
					
            
				}
        
			}
        return true;
			
    
		} else  {
		
        return false;
			
    
		}

	}


}