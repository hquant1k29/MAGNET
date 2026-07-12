public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner scan = new Scanner (System.in);
		 
    int dim = scan.nextInt ();
		
    int twoDArray [][] = new int [dim] [dim];
		 
    for (int x = 0;
		 x < dim;
		 x ++)  {
		
        for (int y = 0;
			 y < dim;
			 y ++)  {
			
            twoDArray [x][y] = scan.nextInt ();
				
        
			}
    
		}
    int sumDiagonalLtoR = 0;
		
    for (int a = 0;
		 a < dim;
		 a ++)  {
		
        sumDiagonalLtoR += twoDArray [a][a];
			
    
		}
    int sumDiagonalRtoL = 0;
		
    for (int b = 0;
		 b < dim;
		 b ++)  {
		
        sumDiagonalRtoL += twoDArray[ b][dim - 1 - b];
			
    
		}
    int result = sumDiagonalLtoR + sumDiagonalRtoL;
		
    System.out.println (result);
		

	}


}