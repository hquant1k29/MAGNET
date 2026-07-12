public class GPTCloneBench  {

public boolean equals(Object obj)  {
	
    if(obj == null || getClass() != obj.getClass()) {
		
        return false;
			
    
		}
    Person that = (Person) obj;
		 
    return age == that.age && name.equals(that.name);
		 

	}

}