public class GPTCloneBench  {

private static long calcFactorial(int num, int depth)  {
	
    System.out.println("calcFactorial("+num+")");
		
    if (num <= 1)  {
		
        return 1;
			
    
		}
    long result = calcFactorial(num - 1)*num;
		
    System.out.println("return "+num);
		
    return result;
		 

	}


}