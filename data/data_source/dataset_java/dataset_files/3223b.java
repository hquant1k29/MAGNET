public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner read = new Scanner (System.in);
		 
    int gridSize = read.nextInt ();
		
    int matrix [][] = new int [gridSize] [gridSize];
		 
    for (int row = 0;
		 row < gridSize;
		 row ++)  {
		
        for (int col = 0;
			 col < gridSize;
			 col ++)  {
			
            matrix [row][col] = read.nextInt ();
				
        
			}
    
		}
    int leftToRightDiagSum = 0;
		
    for (int number1 = 0;
		 number1 < gridSize;
		 number1 ++)  {
		
        leftToRightDiagSum += matrix [number1][number1];
			
    
		}
    int rightToLeftDiagSum = 0;
		
    for (int number2 = 0;
		 number2 < gridSize;
		 number2 ++)  {
		
        rightToLeftDiagSum += matrix [number2][gridSize - 1 - number2];
			
    
		}
    int totalSum = leftToRightDiagSum + rightToLeftDiagSum;
		
    System.out.println (totalSum);
		

	}


}