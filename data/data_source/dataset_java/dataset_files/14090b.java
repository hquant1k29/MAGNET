public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    return (other instanceof People) ? ((People) other).name.equals(this.name) && ((People) other).age == this.age : false;
		

	}


}