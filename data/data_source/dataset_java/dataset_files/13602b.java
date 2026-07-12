public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    int num = scanner.nextInt ();
		
    int matrix[][] = new int[num][num];
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		 i < num;
		 i ++)  {
		
        for (int j = 0;
			 j < num;
			 j ++)
            matrix[i][j] = scanner.nextInt ();
			
        sum1 += matrix[i][i];
			
        sum2 += matrix[i][matrix.length - 1 - i];
			
    
		}
    System.out.println (sum1 + sum2);
		

	}


}