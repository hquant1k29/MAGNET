public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess)  {
	
    int count = 0;
		
    for (boolean b : guess) 
        count += b ? 1 : -1;
		
    return count >= 0;
		

	}


}