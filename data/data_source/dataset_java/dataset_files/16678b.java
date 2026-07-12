public class GPTCloneBench  {

 public boolean equals (Object other)  {
	
      if (other == null || getClass() != other.getClass())  {
		
          return false;
			
      
		}
      People otherPeople = (People) other;
		
      if (this == other)  {
		 
          return true;
			 
      
		}
      return name.equals (otherPeople.name) && age == otherPeople.age;
		

	}


}