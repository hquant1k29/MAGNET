public class GPTCloneBench  {

  public void refund (int balance)  {
	
    if (balance >= 10)  {
		
        for (int i=balance;
			 i>=10;
			 i-=10)  {
			
            System.out.println("Balance: " + i);
				
            balance -= 10;
				
        
			}
    
		}
    int numRefunds = balance;
		 
    for(int i = 0;
		 i < numRefunds;
		 i++)  {
		
        System.out.println("Balance: " + (balance - i));
			
    
		}

	}


}