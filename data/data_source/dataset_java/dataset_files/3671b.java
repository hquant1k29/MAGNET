public class GPTCloneBench  {

public static void main(String [] args)  {
	
    int [] [] matrix = new int [] []  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int result = 1;
		
    for (int r = 0;
		 r < matrix.length;
		 r++)  {
		
        result = result * matrix [r] [r];
			
    
		}
    System.out.print("Result: " + result);
		

	}


}