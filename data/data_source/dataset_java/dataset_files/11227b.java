public class GPTCloneBench  {

public boolean equals(Object other)  {
	
    if(other instanceof People)  {
		
        People otherPeople = (People) other;
			
        return this.age == otherPeople.age && this.name.equals(otherPeople.name);
			
    
		}
    return false;
		

	}


}