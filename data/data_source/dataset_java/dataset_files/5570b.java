public class GPTCloneBench  {

public static void main(String[] args)  {
	 
    int n = 7;
		
    int counter;
		
    int mid = n / 2;
		
    for(int i=0;
		 i < n;
		 i++) {
		
        counter = Math.abs(mid-i) + 1;
			
        for(int j = 0;
			 j < counter;
			 j++) {
			
            System.out.print("*");
				
        
			}
        System.out.println("");
			
    
		}

	}


}