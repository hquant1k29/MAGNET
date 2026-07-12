public class GPTCloneBench  {

public boolean equals(Object o)  {
	
    if(o == null)  {
		
        return false;
			
    
		}
    if(getClass() != o.getClass())  {
		
        return false;
			
    
		}
    Person person = (Person) o;
		
    return age == person.age && (name != null ? name.equals(person.name) : person.name == null);
		

	}


}