public class GPTCloneBench  {

 public boolean equals (Object other)  {
	
      if (this == other)  {
		 
          return true;
			 
      
		}
      if (other == null || getClass () != other.getClass ())  {
		
          return false;
			
      
		}
      People otherPeople = (People) other;
		
      return Objects.equals(name, otherPeople.name) && Objects.equals(age, otherPeople.age);
		

	}


}