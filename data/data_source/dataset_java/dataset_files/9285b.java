public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt();
		
    int leftDiagStart = 0;
		
    int rightDiagStart = n - 1;
		
    int leftTot = 0;
		
    int rightTot = 0;
		
    int arr [][] = new int [n][n];
		
    for (int row = 0;
		 row < n;
		 row++)  {
		
        for (int col = 0;
			 col < n;
			 col++)  {
			
            arr [row][col] = in.nextInt();
				
        
			}
    
		}
    for (int row = 0;
		 row < n;
		 row++)  {
		
        boolean leftFound = false;
			
        boolean rightFound = false;
			
        leftDiagStart++;
			
        for (int col = 0;
			 col < n;
			 col++)  {
			
            if (leftDiagStart == col && !leftFound)  {
				
                leftTot = leftTot + arr [row][col];
					
                leftFound = true;
					
            
				}
            if (rightDiagStart == col && !rightFound)  {
				
                rightTot = rightTot + arr [row][col];
					
                rightFound = true;
					
            
				}
        
			}
        rightDiagStart--;
			
    
		}
    int diff = leftTot - rightTot;
		
    System.out.println (Math.abs (diff));
		

	}


}