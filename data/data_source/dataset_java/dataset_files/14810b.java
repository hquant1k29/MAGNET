public class GPTCloneBench  {

 public boolean equals (Object other)  {
	
      if (this == other)  {
		 
          return true;
			 
      
		}
      if (other == null || getClass () != other.getClass ())  {
		
          return false;
			
      
		}
      People otherPeople = (People) other;
		
      boolean result = name.equals (otherPeople.name) && age == otherPeople.age;
		
      return result;
		

	}


}