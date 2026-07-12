public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    return (other instanceof People) && (name != null && name.equals(((People) other).name)) && (age == ((People) other).age);
		

	}


}