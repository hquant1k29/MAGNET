public class GPTCloneBench  {

 public void refund (int balance)  {
	 
    while (balance > 0)  {
		 
        int amount = Math.min(10, balance);
			 
        balance-=amount;
			 
        System.out.println("Balance: " + balance);
			 
    
		} 

	}


}