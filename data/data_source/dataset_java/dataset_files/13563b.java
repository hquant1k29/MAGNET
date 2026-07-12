public class GPTCloneBench  {

public static int solution(Integer number)  {
	    
    return Collections.max(
        Arrays.stream(Integer.toBinaryString(number).split("1"))
        .filter(s -> s.contains("0"))
        .map(String::length)
        .collect(Collectors.toList()));
		

	}


}