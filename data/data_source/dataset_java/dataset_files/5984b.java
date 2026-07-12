public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    boolean result;
		
    if (other == null)  {
		
        result = false;
			
    
		} else  {
		
        if (getClass () == other.getClass ())  {
			
            People otherPeople = (People) other;
				
            result = name.equals (otherPeople.name) && age == otherPeople.age;
				
        
			} else  {
			
            result = false;
				
        
			}
    
		}
    return result;
		

	}


}