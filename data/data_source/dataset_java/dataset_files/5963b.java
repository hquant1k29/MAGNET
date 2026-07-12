public class GPTCloneBench  {

public void refund (int balance)  {
	
    while (balance > 10)  {
		
        System.out.println ("Balance: " + balance);
			
        balance -= 10;
			
    
		}
    while (balance > 0)  {
		
        System.out.println ("Balance: " + balance);
			
        balance -= 1;
			
    
		}
    if (balance == 0)  {
		
        System.out.println ("Final balance: 0");
			
    
		}

	}


}