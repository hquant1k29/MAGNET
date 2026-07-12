public class GPTCloneBench  {

public boolean equals (Object obj)  {
	
    if (obj == null)  {
		
        return false;
			
    
		}
    if (! Person.class.isAssignableFrom (obj.getClass ()))  {
		
        return false;
			
    
		}
    final Person other = (Person) obj;
		
    if (this.name == null)  {
		
        if (other.name != null)  {
			
            return false;
				
        
			} 
    
		} else  {
		
        if (! this.name.equals (other.name))  {
			
            return false;
				
        
			}
    
		}
    if (this.age != other.age)  {
		
        return false;
			
    
		}
    return true;
		

	}


}