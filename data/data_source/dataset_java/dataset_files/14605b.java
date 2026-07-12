public class GPTCloneBench  {

public static void main (String [] args)  {
	
    long a = 1024;
		
    long sA = calcSum(1000, a);
		
    long b = 9_765_625;
		
    long sB = calcSum(1000, b);
		
    long c = 10_000_000_000L;
		
    long res = computeAnswer(sA, sB, a, b, c);
		
    System.out.println (res);
		

	}


}