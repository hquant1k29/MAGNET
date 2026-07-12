public class GPTCloneBench  {

public boolean equals(Object other)  {
	
    return (other instanceof People) && ((((People) other).age == this.age) && (((People) other).name.equals(this.name)));
		

	}


}