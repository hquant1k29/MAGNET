public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] [] numArray =  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int calc = 1;
		
    for (int i = 0;
		 i < numArray.length;
		 i ++)  {
		
        calc *= numArray [i] [i];
			
    
		}
    System.out.println ("Calc: " + calc);
		

	}


}