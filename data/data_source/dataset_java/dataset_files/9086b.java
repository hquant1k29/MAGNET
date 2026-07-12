public class GPTCloneBench  {

 bool isPrime(int number)  {
	
    if(number == 0 || number == 1) return false;
		
    if(number == 2) return true;
		
    int root = sqrt(number);
		
    for(int i = 2;
		 i <= root;
		 i++) {
		if(number % i == 0) return false;
		}
    return true;
		 

	}


}