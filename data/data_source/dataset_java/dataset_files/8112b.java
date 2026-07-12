public class GPTCloneBench  {

 public void refund (int balance)  {
	
    boolean done = false;
		
    while (!done)  {
		
        if (balance >= 10)  {
			
            System.out.println("Balance: " + balance);
				
            balance -= 10;
				
        
			} else  {
			
            done = true;
				
        
			}
    
		}
    while (balance >= 0)  {
		
        System.out.println("Balance: " + balance);
			
        balance -= 1;
			
    
		}

	}


}