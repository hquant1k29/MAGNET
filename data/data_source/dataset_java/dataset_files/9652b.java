public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] coins = new int []  {
		1, 2, 3, 4, 5
		};
    int money = 600;
		
    int [] [] recorded = new int [money + 1] [coins.length];
		
    for (int k = 0;
		
    k < coins.length;
		 k ++)  {
		
        recorded [0] [k] = 1;
			
    
		}
    for (int i = 1;
		
    i <= money;
		 i ++)  {
		
        for (int coin_idx = 0;
			
        coin_idx < coins.length;
			 coin_idx ++)  {
			
            int with, without;
				
            with = (i - coins [coin_idx] < 0) ? 0 : recorded [i - coins [coin_idx]] [coin_idx];
				
            without = (coin_idx - 1 < 0) ? 0 : recorded [i] [coin_idx -1];
				
            recorded [i] [coin_idx] = with + without;
				
        
			}
    
		}
    System.out.print (recorded [money] [coins.length - 1]);
		

	}


}