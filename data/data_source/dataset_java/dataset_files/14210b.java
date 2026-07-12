public class GPTCloneBench  {

 public boolean equals (Object other)  {
	
      if (other instanceof People && this == other)  {
		
          return true;
			
      
		}
      if ((other == null) || !(other instanceof People))  {
		
          return false;
			
      
		}
      People otherPeople = (People) other;
		
      return name.equals (otherPeople.name) && age == otherPeople.age;
		

	}


}