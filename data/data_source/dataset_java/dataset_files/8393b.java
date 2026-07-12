public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    int size = input.nextInt ();
		
    int arr [] [] = new int [size] [size];
		
    for (int row = 0;
		 row < size;
		 row ++)  {
		
        for (int col = 0;
			 col < size;
			 col ++)  {
			
            arr [row] [col] = input.nextInt ();
				
        
			}
    
		}
    int leftSum = 0;
		
    for (int i = 0;
		 i < size;
		 i ++)
        leftSum += arr [i] [i];
		
    int rightSum = 0;
		
    for (int i = 0;
		 i < size;
		 i ++)
        rightSum += arr [i] [size - 1 - i];
		
    System.out.println (leftSum + rightSum);
		

	}


}