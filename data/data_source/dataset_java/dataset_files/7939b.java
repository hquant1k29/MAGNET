public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt();
		
    int leftDiagStart = 0;
		
    int rightDiagStart = n - 1;
		
    int leftSum = 0;
		
    int rightSum = 0;
		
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
				
                leftSum = leftSum + arr [row][col];
					
                leftFound = true;
					
            
				}
            if (rightDiagStart == col && !rightFound)  {
				
                rightSum = rightSum + arr [row][col];
					
                rightFound = true;
					
            
				}
        
			}
        rightDiagStart--;
			
    
		}
    int difference = leftSum - rightSum;
		
    System.out.println (Math.abs (difference));
		

	}


}