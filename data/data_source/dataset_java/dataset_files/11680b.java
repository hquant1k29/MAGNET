public class GPTCloneBench  {

public boolean equals(Object obj)  {
	
    if(this == obj)  {
		
        return true;
			
    
		}
    if(obj == null)  {
		
        return false;
			
    
		}
    if(getClass() != obj.getClass())  {
		
        return false;
			
    
		}
    Person other = (Person) obj;
		
    if(name != null ? !name.equals(other.name) : other.name != null)  {
		
        return false;
			
    
		}
    return age == other.age;
		

	}


}