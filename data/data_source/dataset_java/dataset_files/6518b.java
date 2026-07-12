public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int num = scan.nextInt ();
		
    int matrix [] [] = new int [num] [num];
		
    for (int i = 0;
		 i < num;
		 i ++)  {
		
        for (int j = 0;
			 j < num;
			 j ++)  {
			
            matrix [i] [j] = scan.nextInt ();
				
        
			}
    
		}
    int leftDiagonal = 0;
		 
    int rightDiagonal = 0;
		 
    for (int i = 0;
		 i < num;
		 i ++)  {
		
        leftDiagonal += matrix [i] [i];
			
        rightDiagonal += matrix [i] [num -1 -i];
			
    
		}
    System.out.println (leftDiagonal + rightDiagonal);
		

	}


}