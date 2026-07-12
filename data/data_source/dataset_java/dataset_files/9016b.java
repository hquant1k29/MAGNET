public class GPTCloneBench  {

static String shuffle (String sequence)  {
	
    if (sequence.length() <= 1)  {
		return sequence;
		}
    int half = sequence.length() / 2;
		
    String mix1 = shuffle(sequence.substring(0, half));
		
    String mix2 = shuffle(sequence.substring(half));
		
    return Math.random() > 0.5 ? mix1 + mix2 : mix2 + mix1;
		

	}


}