public class GPTCloneBench  {

public double getSum()  {
	
    double result = this.amount;
		
    if (this.subAccounts != null)
        result += this.subAccounts.stream().collect(summingDouble(Balance::getSum));
		
    return result;
		

	}


}