public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    if (!(other instanceof People))  {
		
        return false;
			
    
		}
    People otherPeople = (People) other;
		
    return (name == null ? otherPeople.name == null : name.equals(otherPeople.name)) && age == otherPeople.age;
		

	}


}