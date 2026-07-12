public class GPTCloneBench  {

 public static void main (String [] args)  {
	Scanner inp = new Scanner (System.in);
		 
    int dimen = inp.nextInt ();
		
    int twodarr [][] = new int [dimen] [dimen];
		 
    for (int n = 0;
		 n < dimen;
		 n ++)  {
		
        for (int m = 0;
			 m < dimen;
			 m ++)  {
			
            twodarr [n][m] = inp.nextInt ();
				
        
			}
    
		}
    int lsum = 0;
		
    for (int i = 0;
		 i < dimen;
		 i ++)  {
		
        lsum += twodarr [i][i];
			
    
		}
    int rsum = 0;
		
    for (int j = 0;
		 j < dimen;
		 j ++)  {
		
        rsum += twodarr [j][dimen - 1 - j];
			
    
		}
    int total = lsum + rsum;
		
    System.out.println (total);
		

	}


}