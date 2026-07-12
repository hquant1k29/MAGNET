public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner scann = new Scanner (System.in);
		 
    int dimensionality = scann.nextInt ();
		
    int arrayOne [] [] = new int [dimensionality] [dimensionality];
		 
    for (int x = 0;
		 x < dimensionality;
		 x ++)  {
		
        for (int y = 0;
			 y < dimensionality;
			 y ++)  {
			
            arrayOne [x][y] = scann.nextInt ();
				
        
			}
    
		}
    int leftToRightTotal = 0;
		
    for (int a = 0;
		 a < dimensionality;
		 a ++)  {
		
        leftToRightTotal += arrayOne [a][a];
			
    
		}
    int rightToLeftTotal = 0;
		
    for (int b = 0;
		 b < dimensionality;
		 b ++)  {
		
        rightToLeftTotal += arrayOne[ b][dimensionality - 1 - b];
			
    
		}
    int endResult = leftToRightTotal + rightToLeftTotal;
		
    System.out.println (endResult);
		

	}


}