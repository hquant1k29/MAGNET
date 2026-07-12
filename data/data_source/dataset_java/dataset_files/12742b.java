public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess) {
	
    int count = 0;
		
    for(boolean b : guess) {
		
        count += b ? 1 : 0;
			
    
		}
    return count * 2 >= guess.length;
		

	}


}