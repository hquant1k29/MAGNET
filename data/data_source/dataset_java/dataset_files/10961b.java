public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    if (this == other) return true;
		
    if (other == null || getClass() != other.getClass()) return false;
		
    People that = (People) other;
		
    return age == that.age && Objects.equals(name, that.name);
		

	}


}