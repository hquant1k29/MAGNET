public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess)  {
	
    int variableTrue = (int) Stream.of(guess).filter(p -> p == true).count();
		
    return variableTrue >= guess.length/2;
		

	}


}