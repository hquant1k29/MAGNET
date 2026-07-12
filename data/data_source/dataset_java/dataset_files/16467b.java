public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    int size = input.nextInt ();
		
    int arr [] [] = new int [size] [size];
		
    int sumLeft = 0, sumRight = 0;
		
    for (int i = 0;
		 i < size;
		 i ++)  {
		
        for (int j = 0;
			 j < size;
			 j ++)
            arr [i] [j] = input.nextInt ();
			
        sumLeft += arr [i] [i];
			
        sumRight += arr [i] [size - 1 - i];
			
    
		}
    System.out.println (sumLeft + sumRight);
		

	}


}