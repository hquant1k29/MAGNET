public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess) {
	
    return IntStream.range(0, guess.length).map(i -> guess[i] ? 1 : -1).sum() >= 0;
		

	}


}