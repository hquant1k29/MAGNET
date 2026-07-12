public class GPTCloneBench  {

public boolean equals(Object o)  {
	
    if (this == o) return true;
		
    if(!(o instanceof Person)) return false;
		
    Person person = (Person) o;
		
    return age == person.age && name.equals(person.name);
		

	}


}