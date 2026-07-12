public class GPTCloneBench  {

 public boolean equals (Object other)  {
	return other != null && getClass() == other.getClass() && 
       ((People) other).age == this.age && 
       ((People) other).name.equals(this.name);
		 

	}


}