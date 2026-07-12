public class GPTCloneBench  {

public double getSum()  {
	
    double result = this.amount;
		
    if (this.subAccounts != null)
        result += IntStream.range(0, subAccounts.size()).mapToDouble(i -> subAccounts.get(i).getSum()).sum();
		
    return result;
		

	}


}