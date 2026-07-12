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
    double result = 0;
		
    for (int i = 0;
		
    i < matrix.length;
		 i ++)  {
		
        result = result + Math.log(matrix[i][i]);
			
    
		}
    System.out.println ("Result: " + result);
		

	}


}