public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] coins = new int []  {
		1, 2, 3, 4, 5
		};
    int money = 600;
		
    int [] [] recorder = new int [money + 1] [coins.length];
		
    for (int k = 0;
		 k < coins.length;
		 k ++)  {
		
        recorder [0] [k] = 1;
			
    
		}
    for (int i = 1;
		 i <= money;
		 i ++)  {
		
        for (int coin_index = 0;
			 coin_index < coins.length;
			 coin_index ++)  {
			
            int with, without;
				
            with = (i - coins [coin_index] < 0) ? 0 : recorder [i - coins [coin_index]] [coin_index];
				
            without = (coin_index - 1 < 0) ? 0 : recorder [i] [coin_index - 1];
				
            recorder [i] [coin_index] = with + without;
				
        
			}
    
		}
    System.out.print (recorder [money] [coins.length - 1]);
		

	}


}