public class GPTCloneBench  {

public boolean equals (Object other)  {
	
    if (other == this)  {
		
        return true;
			
    
		}
    if (!(other instanceof People))  {
		
        return false;
			
    
		}
    return name.equals (((People) other).name) && age == ((People) other).age;
		

	}


}