public class GPTCloneBench  {

public boolean equals(Object obj)  {
	
    if (obj == null) return false;
		
    if (!(obj instanceof Person)) return false;
		
    Person p = (Person) obj;
		
    return age == p.age && (name == null ? p.name == null : name.equals(p.name));
		

	}


}