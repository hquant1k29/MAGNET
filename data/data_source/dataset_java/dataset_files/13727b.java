public class GPTCloneBench  {

public static int solution(Integer number)  {
	
    String binary = Integer.toBinaryString(number);
		
    return Stream.of(binary.substring(0, binary.lastIndexOf("1")).split("1"))
        .filter(s -> s.contains("0"))
        .mapToInt(String::length)
        .max()
        .orElse(0);
		

	}


}