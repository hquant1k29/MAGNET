public class GPTCloneBench  {

public static int evenDigits (int n)  {
	
    return ((n & 1) != 0) ? evenDigits (n / 10) : ((n < 10) ? n : n % 10 + evenDigits (n / 10) * 10);
		

	}


}