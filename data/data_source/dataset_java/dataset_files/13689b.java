public class GPTCloneBench  {

public static int solution(int N)  {
	
    String binary = Integer.toBinaryString(N);
		
    String[] zeros = binary.split("1");
		
    int length = 0;
		
    for(String zero : zeros)
        length = Math.max(length, zero.length());
		
    return length;
		

	}


}