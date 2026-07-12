public class GPTCloneBench  {

 public boolean equals (Object other)  {
	boolean result;
		 
   if(other == null || getClass() != other.getClass())  {
		 
      result = false;
			 
   
		} else  {
		 
      People otherPeople = (People) other;
			 
      if(name.equals(otherPeople.name) && age == otherPeople.age)  {
			 
         result = true;
				 
      
			} else  {
			 
         result = false;
				 
      
			} 
   
		} 
   return result;
		 

	}


}