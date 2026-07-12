public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess) {
	
    return Arrays.stream(guess).filter(b -> b).count() >= guess.length / 2.0;
		

	}


}