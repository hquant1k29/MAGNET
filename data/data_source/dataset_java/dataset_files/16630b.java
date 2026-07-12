public class GPTCloneBench  {

public int solution(int N)  {
	
    return Integer.toBinaryString(N)
                  .split("1")
                  [0]
                  .chars()
                  .map(x -> x == '0' ? 1 : 0)
                  .max()
                  .orElse(0);
		

	}


}