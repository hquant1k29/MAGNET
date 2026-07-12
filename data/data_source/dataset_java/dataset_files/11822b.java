public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess)  {
	
    int count = (int) Arrays.stream(guess).filter(x->x).count();
		
    return count >= guess.length - count;
		

	}


}