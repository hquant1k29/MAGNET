public class GPTCloneBench  {

 public boolean equals (Object obj)  {
	
    if (obj == null || obj.getClass() != getClass())  {
		
        return false;
			
    
		}
    final Person other = (Person) obj;
		
    if (this.name == null)  {
		
        if (other.name != null)  {
			
            return false;
				
        
			}
    
		} else if (!Objects.equals(this.name, other.name))  {
		
        return false;
			
    
		}
    if (this.age != other.age)  {
		
        return false;
			
    
		}
    return true;
		

	}


}