public class GPTCloneBench  {

public static void main (String[] args)  {
	
    Scanner input = new Scanner (System.in);
		
    int n = input.nextInt ();
		
    int matrix [] [] = new int [n] [n];
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        for (int j = 0;
			 j < n;
			 j++)  {
			
            matrix [i] [j] = input.nextInt ();
				
        
			}
    
		}
    int leftDiagonalSum = 0;
		
    for (int i = 0;
		 i < n;
		 i ++)
        leftDiagonalSum += matrix [i] [i];
		
    int rightDiagonalSum = 0;
		
    for (int i = 0;
		 i < n;
		 i ++)
        rightDiagonalSum += matrix [i] [n - 1 - i];
		
    System.out.println (leftDiagonalSum + rightDiagonalSum);
		

	}


}