public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner sc = new Scanner (System.in);
		 
    int size = sc.nextInt ();
		
    int matrix [][] = new int [size] [size];
		 
    for (int row = 0;
		 row < size;
		 row ++)  {
		
        for (int col = 0;
			 col < size;
			 col ++)  {
			
            matrix [row][col] = sc.nextInt ();
				
        
			}
    
		}
    int leftToRightSum = 0;
		
    for (int index1 = 0;
		 index1 < size;
		 index1 ++)  {
		
        leftToRightSum += matrix [index1][index1];
			
    
		}
    int rightToLeftSum = 0;
		
    for (int index2 = 0;
		 index2 < size;
		 index2 ++)  {
		
        rightToLeftSum += matrix [index2][size - 1 - index2];
			
    
		}
    int result = leftToRightSum + rightToLeftSum;
		
    System.out.println (result);
		

	}


}