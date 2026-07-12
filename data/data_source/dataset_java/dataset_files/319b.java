public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int [] [] matrix = new int [] []  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int result = 0;
		
    for (int i = 0;
		
    i < matrix.length;
		 i ++)  {
		
        result = (int)(result + (Math.exp(matrix[i][i]) % (2^i)));
			
    
		}
    System.out.println ("Result: " + result);
		

	}


}