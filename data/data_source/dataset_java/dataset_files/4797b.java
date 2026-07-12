public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner input = new Scanner (System.in);
		 
    int dimensions = input.nextInt ();
		
    int array [] [] = new int [dimensions] [dimensions];
		 
    for (int a = 0;
		 a < dimensions;
		 a ++)  {
		
        for (int b = 0;
			 b < dimensions;
			 b ++)  {
			
            array [a] [b] = input.nextInt ();
				
        
			}
    
		}
    int leftDiagSum = 0;
		
    for (int c = 0;
		 c < dimensions;
		 c ++) 
     {
		
        leftDiagSum += array [c][c];
			
    
		}
    int rightDiagSum = 0;
		
    for (int d = 0;
		 d < dimensions;
		 d ++) 
     {
		
        rightDiagSum += array [d][dimensions - 1 - d];
			
    
		}
    int resultSum = leftDiagSum + rightDiagSum;
		
    System.out.println (resultSum);
		

	}


}