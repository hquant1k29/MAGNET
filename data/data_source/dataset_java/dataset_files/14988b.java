public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    if (other == this)  {
		
        return true;
			
    
		}
    if (!(other instanceof People))  {
		
        return false;
			
    
		}
    People otherPeople = (People) other;
		
    return age == otherPeople.age && name.equals(otherPeople.name);
		

	}


}