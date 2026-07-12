public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    int n = scanner.nextInt ();
		
    int a [][] = new int [n][n];
		
    int sumL = 0, sumR = 0;
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        for (int j = 0;
			 j < n;
			 j++)  {
			
            a [i][j] = scanner.nextInt ();
				
            if (i == j) sumL += a[i][j];
				
            if (i + j == n - 1) sumR += a[i][j];
				
        
			}
    
		}
    System.out.println (sumL + sumR);
		

	}


}