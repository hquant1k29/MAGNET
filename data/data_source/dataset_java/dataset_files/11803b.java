public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    int num = scanner.nextInt ();
		
    int [][] arr = new int [num] [num];
		
    int sumA = 0, sumB = 0;
		
    for (int i = 0;
		 i < num;
		 i ++)  {
		
        for (int j = 0;
			 j < num;
			 j ++)
            arr [i] [j] = scanner.nextInt ();
			
        sumA += arr [i] [i];
			
        sumB += arr [i] [num - 1 -i];
			
    
		}
    System.out.println (sumA + sumB);
		

	}


}