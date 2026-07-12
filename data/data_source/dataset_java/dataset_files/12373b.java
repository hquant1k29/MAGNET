public class GPTCloneBench  {

 public int loneSum (int a, int b, int c)  {
	
    int sum = 0;
		
    int[] arr =  {
		a, b, c
		};
    for (int i : arr) sum += i;
		
    if (a == b) sum -= a+b;
		
    if (a == c) sum -= a+c;
		
    if (b == c) sum -= b+c;
		
    return sum;
		

	}


}