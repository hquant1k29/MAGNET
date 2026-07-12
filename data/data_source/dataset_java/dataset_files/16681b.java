public class GPTCloneBench  {

public static int solution(Integer n)  {
	
    return Arrays.stream(n.toBinaryString(n).split("1")).mapToInt(String::length).max().orElse(0);
		

	}


}