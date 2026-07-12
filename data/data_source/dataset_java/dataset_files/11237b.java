public class GPTCloneBench  {

public int solution(int N)  {
	
    return Arrays.stream(Integer.toBinaryString(N)
            .split("1"))
            .filter(s -> !s.isBlank())
            .mapToInt(String::length)
            .max()
            .getAsInt();
		

	}


}