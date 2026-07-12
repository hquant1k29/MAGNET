public class GPTCloneBench  {

 public static void main (String [] args) {
	
    String str = "aaabbbbbaccc";
		
    char array[] = str.toCharArray();
		
    str = "";
		
    int counter;
		
    for(int i=0;
		 i<array.length;
		 i++) {
		
        counter = 1;
			
        for(int j=i+1;
			 j<array.length;
			 j++) {
			
            if(array[i]==array[j]) {
				
                counter++;
					
            
				}
        
			}
        str = str + array[i] + counter;
			
        array[i] = 0;
			
    
		}
    System.out.println("result is = " + str);
		

	}


}