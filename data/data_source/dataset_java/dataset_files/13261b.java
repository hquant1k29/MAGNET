public class GPTCloneBench  {

public boolean equals(Object other)  {
	
    if (other == null) return false;
		
    if (getClass() != other.getClass()) return false;
		
    final People otherPeople = (People) other;
		
    return Objects.equals(this.age, otherPeople.age) && Objects.equals(this.name, otherPeople.name);
		

	}


}