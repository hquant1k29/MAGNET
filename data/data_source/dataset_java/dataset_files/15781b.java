public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess)  {
	
    int trueFalseDifference = 0;
		
    for (boolean b : guess)
        trueFalseDifference += b ? 1 : -1;
		
    return trueFalseDifference >= 0;
		

	}


}