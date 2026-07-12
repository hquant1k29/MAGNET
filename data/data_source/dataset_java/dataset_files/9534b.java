public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    int size = input.nextInt ();
		
    int arr [] [] = new int [size] [size];
		
    for (int i = 0;
		 i < size;
		 i ++)  {
		
        for (int j = 0;
			 j < size;
			 j ++)  {
			
            arr [i] [j] = input.nextInt ();
				
        
			}
    
		}
    int left = 0;
		
    for (int i = 0;
		 i < size;
		 i ++)
        left += arr [i] [i];
		
    int right = 0;
		
    for (int i = 0;
		 i < size;
		 i ++)
        right += arr [i] [size -1 -i];
		
    System.out.println (left + right);
		

	}


}