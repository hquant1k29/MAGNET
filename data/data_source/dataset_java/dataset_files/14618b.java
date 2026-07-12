public class GPTCloneBench  {

public boolean equals(Object other)  {
	
    if (this == other) return true;
		
    if (other == null || getClass() != other.getClass()) return false;
		
    People people = (People) other;
		
    return age == people.age && name.equals(people.name);
		

	}


}