public class GPTCloneBench  {

// using try-with-resources to close the scanner
public static void main(String[] args)  {
	
    try (Scanner in = new Scanner(System.in))  {
		
        int n = in.nextInt();
			
        int[][] matrix = new int[n][n];
			
        for (int i = 0;
			 i < n;
			 i++)  {
			
            for (int j = 0;
				 j < n;
				 j++)  {
				
                matrix[i][j] = in.nextInt();
					
            
				}
        
			}
        int leftManualSum = 0, rightManualSum = 0;
			
        for (int i = 0;
			 i < n;
			 i++)  {
			
            leftManualSum += matrix[i][i];
				
            rightManualSum += matrix[i][n - i - 1];
				
        
			}
        int sum = leftManualSum + rightManualSum;
			
        System.out.println(sum);
			
    
		}

	}


}