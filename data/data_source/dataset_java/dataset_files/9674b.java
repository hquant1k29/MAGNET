public class GPTCloneBench  {

public String startOz(String str) {
	
    int len = str.length ();
		
    
    if (len < 1)  {
		
        return new String ("");
			
    
		} 
    else if (len > 1 && str.charAt (0) == 'o' && str.charAt (1) == 'z')  {
		
        return new String ("oz");
			
    
		} 
    else  {
		
        if (str.charAt (0) == 'o')  {
			
            return new String ("o");
				
        
			} 
        else if (str.charAt (1) == 'z')  {
			
            return new String ("z");
				
        
			} 
        else  {
			
            return new String ("");
				
        
			}
    
		}

	}


}