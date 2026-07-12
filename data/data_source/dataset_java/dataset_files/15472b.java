public class GPTCloneBench  {

 public boolean equals (Object other)  {
	boolean result = false;
		 
   if(other != null && other instanceof People)  {
		 
      People otherPeople = (People) other;
			 
      result = name.equals(otherPeople.name) && age == otherPeople.age;
			 
   
		} 
   return result;
		 

	}


}