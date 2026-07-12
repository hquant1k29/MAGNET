public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] [] matriz =  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int total = 1;
		
    for (int i = 0;
		 i < matriz.length;
		 i ++)  {
		
        total *= matriz [i] [i];
			
    
		}
    System.out.println ("Total: " + total);
		

	}


}