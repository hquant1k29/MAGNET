public class GPTCloneBench  {

// Using streams to sum up the diagonals
public static void main(String[] args)  {
	
    Scanner in = new Scanner(System.in);
		
    int n = in.nextInt();
		
    int[][] a = new int[n][n];
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        for (int j = 0;
			 j < n;
			 j++)  {
			
            a[i][j] = in.nextInt();
				
        
			}
    
		}
    int leftDiagonal = IntStream.range(0, n).reduce(0, (sum, i) -> sum + a[i][i]);
		
    int rightDiagonal = IntStream.range(0, n).reduce(0, (sum, i) -> sum + a[i][n - i - 1]);
		
    System.out.println(leftDiagonal + rightDiagonal);
		

	}


}