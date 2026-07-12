public class GPTCloneBench  {

public static void main(String[] args) {
	
    String s = "harikrishna";
		
    String s2 = "";
		
    int i = 0;
		
    while(i < s.length()) {
		
        Boolean found = false;
			
        int j = 0;
			
        while(j < s2.length()) {
			
            if(s.charAt(i) == s2.charAt(j)) {
				
                found = true;
					
                break;
					
            
				}
            j++;
				
        
			}
        if(found == false) {
			
            s2 = s2.concat(String.valueOf(s.charAt(i)));
				
        
			}
        i++;
			
    
		} 
    System.out.println(s2);
		

	}


}