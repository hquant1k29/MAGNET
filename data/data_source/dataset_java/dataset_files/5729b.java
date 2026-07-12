public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int n = 7;
		
    int counter;
		
    int mid = n / 2;
		
    //number of stars per line
    for(int i = 0;
		 i < n;
		 i++) {
		
        counter = Math.abs(mid - i) + 1;
			
        //print out stars per line
        while (counter > 0) {
			
            System.out.print("*");
				
            counter--;
				
        
			}
        System.out.println();
			
    
		}

	}


}