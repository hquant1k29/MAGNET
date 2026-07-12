public class GPTCloneBench  {

 bool isPrime(int number)  {
	
    if (number == 2) return true;
		
    if (number == 1 || number % 2 == 0) return false;
		
    for (int i = 3;
		 i * i <= number;
		 i = i + 2) 
     {
		if (number % i == 0) return false;
		}
    return true;
		

	}


}