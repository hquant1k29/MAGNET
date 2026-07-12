public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    Set < Integer > unique = new HashSet < > ();
		
    for (int num : nums)  {
		
        if (! unique.contains (num))  {
			
            unique.add (num);
				
        
			} else  {
			
            unique.remove (num);
				
        
			}
    
		}
    return unique.iterator ().next ();
		

	}


}