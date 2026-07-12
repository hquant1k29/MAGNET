public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int size = scan.nextInt ();
		
    int arr[][] = new int [size][size];
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		 i < size;
		 i ++)  {
		
        for (int j = 0;
			 j < size;
			 j ++)
            arr[i][j] = scan.nextInt ();
			
        sum1 += arr[i][i];
			
        sum2 += arr[i][arr.length - 1 - i];
			
    
		}
    System.out.println (sum1 + sum2);
		

	}


}