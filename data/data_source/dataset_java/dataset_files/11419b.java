public class GPTCloneBench  {

  public void refund (int balance)  {
	
    while(balance > 0)  {
		
        if (balance >= 10)  {
			 
            System.out.println("Balance: " + (balance-10));
				
            balance -= 10;
				 
        
			} else  {
			
            System.out.println("Balance: " + balance);
				
            balance--;
				
        
			}
    
		}

	}


}