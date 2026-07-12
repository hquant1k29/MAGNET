public class GPTCloneBench  {

public static void main (String [] args)  {
	 
    Scanner sc = new Scanner (System.in);
		 
    int length = sc.nextInt ();
		 
    int leftDiagonalsIndex = 0;
		 
    int rightDiagonalsIndex = length;
		 
    int sumLeft = 0;
		 
    int sumRight = 0;
		 
    int twoDimensionalArray [][] = new int [length] [length];
		 
    for (int i = 0;
		 
    i < length;
		 i ++)  {
		 
        for (int j = 0;
			 
        j < length;
			 j ++)  {
			 
            twoDimensionalArray [i] [j] = sc.nextInt ();
				 
        
			} 
    
		} 
    for (int i = 0;
		 
    i < length;
		 i ++)  {
		 
        boolean leftBoundNotFound = true;
			 
        boolean rightBoundNotFound = true;
			 
        rightDiagonalsIndex = -- rightDiagonalsIndex;
			 //subtracting one from right
        for (int j = 0;
			 
        j < length;
			 j ++)  {
			 
            if (leftDiagonalsIndex == j && leftBoundNotFound)  {
				 //checking if left is found
                sumLeft = sumLeft + twoDimensionalArray [i] [j];
					 
                leftBoundNotFound = false;
					 
            
				} 
            if (rightDiagonalsIndex == j && rightBoundNotFound)  {
				 //checking if right is found
                sumRight = sumRight + twoDimensionalArray [i] [j];
					 
                rightBoundNotFound = false;
					 
            
				} 
        
			} 
        leftDiagonalsIndex = ++ leftDiagonalsIndex;
			 //adding one to left
    
		} 
    int difference = sumLeft - sumRight;
		 
    System.out.println (Math.abs (difference));
		 

	}


}