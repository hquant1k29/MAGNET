public class GPTCloneBench  {

 public boolean equals (Object obj)  {
	
    if (obj == null || !obj.getClass().equals(Person.class))  {
		
        return false;
			
    
		}
    final Person other = (Person) obj;
		
    if (Objects.equals(this.name, other.name) && this.age == other.age)  {
		
        return true;
			
    
		} else  {
		
         return false;
			
    
		}

	}


}