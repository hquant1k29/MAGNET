public class GPTCloneBench  {

public double getSum() {
	
    return this.subAccounts == null ? this.amount : this.amount + subAccounts.stream().mapToDouble(Balance::getSum).sum();
		

	}


}