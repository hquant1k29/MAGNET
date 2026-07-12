public class GPTCloneBench  {

public boolean equals(Object obj)  {
	
    if(obj instanceof Person) {
		
        Person other = (Person) obj;
			
        return name.equals(other.name) && age == other.age;
			
    
		}
    return false;
		

	}


}