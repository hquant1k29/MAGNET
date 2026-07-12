public class GPTCloneBench  {

 public static boolean areAnagrams (String one, String two)  {
	
    if (one.length () == two.length ())  {
		
        return one.toLowerCase().chars().sum() == two.toLowerCase().chars().sum();
			
    
		}
    return false;
		

	}


}