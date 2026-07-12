public class GPTCloneBench  {

public static void main(String[] args) {
	
    String s = "harikrishna";
		
    String s2 = "";
		
    for(int i=0;
		 i<s.length();
		 i++) {
		
        boolean found=false;
			
        for(int j=0;
			 j<s2.length();
			 j++) {
			
            if(s.charAt(i)==s2.charAt(j)) {
				
                found=true;
					
                break;
					
            
				}
        
			}
        if(found==false) {
			
            s2+=s.charAt(i);
				 
        
			}
    
		}
    System.out.println(s2);
		

	}


}