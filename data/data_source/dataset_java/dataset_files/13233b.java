public class GPTCloneBench  {

public boolean equals(Object o) {
	
    if(!(o instanceof Person))  {
		
        return false;
			
    
		}
    if(o == this)  {
		
        return true;
			
    
		}
    Person other = (Person) o;
		
    return other.name.equals(this.name) && other.age == this.age;
		

	}


}