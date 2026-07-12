public class GPTCloneBench  {

 public static void main(String[] args) {
	
    System.out.println("Please enter a string");
		
    try(java.util.Scanner sc = new java.util.Scanner(System.in)) {
		
        String givenString = sc.nextLine();
			
        int[] array = new int[256];
			
        for(char ch : givenString.toCharArray()) {
			
            array[ch]++;
				
        
			}
        for(int i=0;
			 i<256;
			 ++i) {
			
            if(array[i] > 0) {
				
                System.out.println((char)i + ((array[i]>1)? " - " + array[i] : ""));
					
            
				}
        
			}
    
		}

	}


}