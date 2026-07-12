public class GPTCloneBench  {

 public boolean equals (Object obj)  {
	
    if (obj == null || obj.getClass() != Person.class)  {
		
        return false;
			
    
		}
    final Person other = (Person) obj;
		
    if (this.name == null)  {
		
        if (other.name != null)  {
			
            return false;
				
        
			}
    
		} else if (!this.name.equals(other.name))  {
		
        return false;
			
    
		}
    if (this.age != other.age)  {
		
        return false;
			
    
		}
    return true;
		

	}


}