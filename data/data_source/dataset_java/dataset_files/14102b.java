public class GPTCloneBench  {

public boolean equals(Object other)  {
	
    if (this == other) return true;
		
    if (!(other instanceof People)) return false;
		
    People otherPeople = (People) other;
		
    return age == otherPeople.age && Objects.equals(name, otherPeople.name);
		

	}

}