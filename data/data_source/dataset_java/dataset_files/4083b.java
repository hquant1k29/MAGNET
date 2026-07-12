public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner scan1 = new Scanner (System.in);
		 
    int length = scan1.nextInt ();
		
    int arr [][] = new int [length] [length];
		 
    for (int n = 0;
		 n < length;
		 n ++)  {
		
        for (int m = 0;
			 m < length;
			 m ++)  {
			
            arr [n][m] = scan1.nextInt ();
				
        
			}
    
		}
    int lsum1 = 0;
		
    for (int i = 0;
		 i < length;
		 i ++)  {
		
        lsum1 += arr [i][i];
			
    
		}
    int rsum1 = 0;
		
    for (int j = 0;
		 j < length;
		 j ++)  {
		
        rsum1 += arr [j][length - 1 - j];
			
    
		}
    int subtotal = lsum1 + rsum1;
		
    System.out.println (subtotal);
		

	}


}