public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    boolean result;
		
    if (other == null)  {
		
        result = false;
			
    
		} else  {
		
        People otherPeople = (People) other;
			
        if (getClass () != otherPeople.getClass ())  {
			
            result = false;
				
        
			} else  {
			
            result = name.equals (otherPeople.name) && age == otherPeople.age;
				
        
			}
    
		}
    return result;
		

	}


}