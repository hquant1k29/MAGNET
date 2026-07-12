public class GPTCloneBench  {

public static void main(String[] args)  {
	
    long base1 = 1024;
		
    long base2 = 9_765_625;
		
    long base3 = 10_000_000_000L;
		
    long solution = compute(base1, base2, base3);
		
    System.out.println(solution);
		

	}


}