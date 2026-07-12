public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess) {
	
    return Arrays.stream(guess).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).getOrDefault(true, 0L) >= guess.length / 2.0;
		

	}


}