public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    if (other == this)  {
		
        return true;
			
    
		}
    if (other == null || getClass() != other.getClass())  {
		
        return false;
			
    
		}
    People otherPeople = (People) other;
		
    return Objects.equals(name, otherPeople.name) && age == otherPeople.age;
		

	}


}