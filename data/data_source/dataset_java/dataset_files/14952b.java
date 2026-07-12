public class GPTCloneBench  {

 
public static void countString (String str)  {
	
    if (str != null)  {
		
        int length = str.length ();
			
        char ch [] = str.toCharArray ();
			
        int[] count=new int[128];
			
        for(int i=0;
			i<str.length();
			i++) {
			 
            count[str.charAt(i)]++;
				
        
			}
        for(int i=0;
			i<size;
			i++) {
			 
            if(count[str.charAt(i)]>0) {
				  
                System.out.println("Number of Occurrence of '" + ch[i] + "' is: " + count[str.charAt(i)]);
					 
            
				}
        
			}
    
		}

	}


}