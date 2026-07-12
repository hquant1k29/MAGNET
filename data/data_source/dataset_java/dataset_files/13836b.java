public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    if (other == null || other.getClass() != this.getClass()) return false;
		
    if (other == this) return true;
		
    People that = (People) other;
		
    return age == that.age && (name == null ? that.name == null : name.equals(that.name));
		

	}


}