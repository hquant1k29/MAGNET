public class GPTCloneBench  {

 public boolean equals (Object other)  {
	
      if (other instanceof People && this == other)  {
		 
          return true;
			 
      
		}
      if (other != null && getClass () == other.getClass ())  {
		
          People otherPeople = (People) other;
			
          return name.equals (otherPeople.name) && age == otherPeople.age;
			
      
		}
      return false;
		

	}


}