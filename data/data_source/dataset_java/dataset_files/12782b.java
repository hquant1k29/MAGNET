public class GPTCloneBench  {

private static int power(int x, int n, Map<Integer, Integer> memo)  {
	
    if (memo.containsKey(n))
        return memo.get(n);
		
    int result;
		
    if (n % 2 == 0)  {
		
        result = power(x, n / 2, memo) * power(x, n / 2, memo);
			
    
		} else  {
		
        result = x * power(x, n - 1, memo);
			
    
		}
    memo.put(n, result);
		
    return result;
		

	}


}