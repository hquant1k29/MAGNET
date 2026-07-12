public class GPTCloneBench  {

public boolean equals(Object obj)  {
	
    if (this == obj) return true;
		
    if (obj == null || getClass() != obj.getClass()) return false;
		
    Person person = (Person) obj;
		
    return age == person.age && Objects.equals(name, person.name);
		

	}


}