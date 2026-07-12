public class GPTCloneBench  {

public boolean equals(Object other)  {
	
    if(this == other) return true;
		
    if(other != null && other instanceof People)  {
		
        People otherPeople = (People) other;
			
        return this.name.equals(otherPeople.name) && this.age == otherPeople.age;
			
    
		}
    return false;
		

	}


}