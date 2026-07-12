public class GPTCloneBench  {

public double getSum()  {
	
    double result = amount;
		
    if (subAccounts != null) 
        result += subAccounts.stream().mapToDouble(Balance::getSum).sum();
		
    return result;
		

	}


}