public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt();
		
    int leftStartDiagonal = 0;
		
    int rightStartDiagonal = n-1;
		
    int leftTotal = 0;
		
    int rightTotal = 0;
		
    int matrix [][] = new int [n][n];
		
    for (int row = 0;
		 row < n;
		 row++)  {
		
        for (int col = 0;
			 col < n;
			 col++)  {
			
            matrix [row][col] = in.nextInt();
				
        
			}
    
		}
    for (int row = 0;
		 row < n;
		 row++)  {
		
        boolean leftFound = false;
			
        boolean rightFound = false;
			
        leftStartDiagonal++;
			
        for (int col = 0;
			 col < n;
			 col++)  {
			
            if (leftStartDiagonal == col && !leftFound)  {
				
                leftTotal = leftTotal + matrix [row][col];
					
                leftFound = true;
					
            
				}
            if (rightStartDiagonal == col && !rightFound)  {
				
                rightTotal = rightTotal + matrix [row][col];
					
                rightFound = true;
					
            
				}
        
			}
        rightStartDiagonal--;
			
    
		}
    int difference = leftTotal - rightTotal;
		
    System.out.println (Math.abs (difference));
		

	}


}