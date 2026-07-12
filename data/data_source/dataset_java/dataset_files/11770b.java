public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
    for(char c: b.toCharArray()) {
		
       if(a.indexOf(c) == -1) {
			
          return false;
				
       
			}
    
		}
    return true;
		

	}


}