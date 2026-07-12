public class GPTCloneBench  {

  public void refund (int balance)  {
	
    while (balance >= 0)  {
		
        int refundAmount = 10 * (balance / 10);
			
        System.out.println("Balance: " + refundAmount);
			
        balance -= 10;
			
    
		}

	}


}