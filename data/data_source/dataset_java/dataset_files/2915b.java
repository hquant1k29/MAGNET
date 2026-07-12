public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner myScan = new Scanner (System.in);
		 
    int dimention = myScan.nextInt ();
		
    int twoDArray [][] = new int [dimention] [dimention];
		 
    for (int x = 0;
		 x < dimention;
		 x ++)  {
		
        for (int y = 0;
			 y < dimention;
			 y ++)  {
			
            twoDArray [x][y] = myScan.nextInt ();
				
        
			}
    
		}
    int laDiagonalSum = 0;
		
    for (int a = 0;
		 a < dimention;
		 a ++)  {
		
        laDiagonalSum += twoDArray [a][a];
			
    
		}
    int raDiagonalSum = 0;
		
    for (int b = 0;
		 b < dimention;
		 b ++)  {
		
        raDiagonalSum += twoDArray[ b][dimention - 1 - b];
			
    
		}
    int answer = laDiagonalSum + raDiagonalSum;
		
    System.out.println (answer);
		

	}


}