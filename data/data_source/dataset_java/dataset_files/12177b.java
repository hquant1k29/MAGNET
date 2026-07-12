public class GPTCloneBench  {

 public boolean equals (Object other)  {
	
      if (this == other)  {
		 
          return true;
			 
      
		} 
      if (other == null || !getClass ().equals (other.getClass ()))  {
		
          return false;
			
      
		}
      People otherPeople = (People) other;
		
      return name.equals (otherPeople.name) && age == otherPeople.age;
		

	}


}