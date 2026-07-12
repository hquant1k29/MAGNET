public class GPTCloneBench  {

public boolean equals(Object other)  {
	
    if(this == other) return true;
		
    if(other == null || this.getClass() != other.getClass()) {
		
        return false;
			
    
		}
    People that = (People) other;
		
    return (this.age == that.age && this.name.equals(that.name));
		

	}


}