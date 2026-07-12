public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    if (!(other instanceof People)) return false;
		
    if (other == this) return true;
		
    return this.age == ((People) other).age && this.name.equals(((People) other).name);
		

	}


}