public class GPTCloneBench  {

 public boolean equals (Object other)  {
	boolean result = false;
		 
   if(other != null)  {
		 
      if(other instanceof People)  {
			 
         People otherPeople = (People) other;
				 
         if(name.equals(otherPeople.name) && age == otherPeople.age)  {
				 
            result = true;
					 
         
				} 
      
			} 
   
		} 
   return result;
		 

	}


}