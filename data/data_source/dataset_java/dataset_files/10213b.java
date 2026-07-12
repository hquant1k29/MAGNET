public class GPTCloneBench  {

public boolean equals(Object o)  {
	
    if(o == null) return false;
		
    if(!(o instanceof Person)) return false;
		
    Person p = (Person)o;
		
    return this.age == p.age && ((this.name == null && p.name == null) || (this.name != null && this.name.equals(p.name)));
		

	}


}