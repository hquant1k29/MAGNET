public class GPTCloneBench  {

bool isPrime (int number)  {
	
    int limit;
		 // Line 1    if (number < 2) return false;
		 // Line 2
    if (number == 2) return true;
		  // Line 3
    if (number % 2 == 0) return false;
		 // Line 4
    limit = (int)sqrt(number);
		 // Line 5
    for (int i = 3;
		 i <= limit;
		 i += 2)  {
		 // Line 6
        if (number % i == 0) return false;
			 // Line 7
    
		}
    return true;
		 // Line 8

	}


}