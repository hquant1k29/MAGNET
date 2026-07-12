public class GPTCloneBench  {

public boolean equals(Object o)  {
	
    if(this == o) return true;
		
    if(o == null || getClass() != o.getClass()) return false;
		
    Person p = (Person) o;
		
    return age == p.age && ((name == p.name) || (name != null && name.equals(p.name)));
		

	}


}