public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    int n = scanner.nextInt ();
		
    int a [] [] = new int [n] [n];
		
    for (int i = 0;
		 i < n;
		 i ++)  {
		
        for (int j = 0;
			 j < n;
			 j ++)  {
			
            a [i] [j] = scanner.nextInt ();
				
        
			}
    
		}
    int l_sum = 0;
		
    for (int i = 0;
		 i < n;
		 i ++)
        l_sum += a [i] [i];
		
    int r_sum = 0;
		
    for (int i = 0;
		 i < n;
		 i ++)
        r_sum += a [i] [n - 1 - i];
		
    int sum = l_sum + r_sum;
		
    System.out.println (sum);
		

	}


}