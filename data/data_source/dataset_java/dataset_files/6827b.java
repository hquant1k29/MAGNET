public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner input = new Scanner(System.in);
		
    int size = input.nextInt();
		
    int[][] array = new int[size][size];
		
    for (int i = 0;
		 i < size;
		 i++)  {
		
        for (int j = 0;
			 j < size;
			 j++)  {
			
            array[i][j] = input.nextInt();
				
        
			}
    
		}
    int firstDiagonal = 0, secondDiagonal = 0;
		
    for (int i = 0;
		 i < size;
		 i++)  {
		
        firstDiagonal += array[i][i];
			
        secondDiagonal += array[i][size - 1 - i];
			
    
		}
    System.out.println(firstDiagonal + secondDiagonal);
		

	}


}