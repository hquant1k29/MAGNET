public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt();
		
    int leftStartDiag = 0;
		
    int rightStartDiag = n-1;
		
    int leftTotal = 0;
		
    int rightTotal = 0;
		
    int mess [][] = new int [n][n];
		
    for (int row = 0;
		 row < n;
		 row++)  {
		
        for (int col = 0;
			 col < n;
			 col++)  {
			
            mess [row][col] = in.nextInt();
				
        
			}
    
		}
    for (int row = 0;
		 row < n;
		 row++)  {
		
        boolean leftFound = false;
			
        boolean rightFound = false;
			
        leftStartDiag++;
			
        for (int col = 0;
			 col < n;
			 col++)  {
			
            if (leftStartDiag == col && !leftFound)  {
				
                leftTotal = leftTotal + mess [row][col];
					
                leftFound = true;
					
            
				}
            if (rightStartDiag == col && !rightFound)  {
				
                rightTotal = rightTotal + mess [row][col];
					
                rightFound = true;
					
            
				}
        
			}
        rightStartDiag--;
			
    
		}
    int diff = leftTotal - rightTotal;
		
    System.out.println (Math.abs (diff));
		

	}


}