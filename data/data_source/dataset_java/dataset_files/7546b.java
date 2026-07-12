public class GPTCloneBench  {

bool isPrime(int number)  {
	
    if (number < 2) return false;
		
    int end = sqrt(number);
		
    for(int i=2;
		 i<=end;
		 i++)
     {
		 if(number % i == 0) return false;
		}
    return true;
		

	}


}