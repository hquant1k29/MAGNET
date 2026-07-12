public class GPTCloneBench  {

public int solution(int N)  {
	
    return Arrays.stream(Integer.toBinaryString(N).split("1"))
                 .max(Comparator.comparingInt(String::length))
                 .get()
                 .length();
		

	}


}