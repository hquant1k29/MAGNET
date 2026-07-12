public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess) {
	
    return Arrays.stream(guess).mapToLong(b -> b ? 1 : 0).sum() * 2 >= guess.length;
		

	}


}