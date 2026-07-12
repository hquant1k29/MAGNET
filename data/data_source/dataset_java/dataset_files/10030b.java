public class GPTCloneBench  {

static String shuffle (String s)  {
	
    if (s.length() <= 1)  {
		return s;
		}
    String part1 = shuffle(s.substring(0, s.length()/2));
		
    String part2 = shuffle(s.substring(s.length()/2));
		
    return Math.random() > 0.5 ? part1 + part2: part2 + part1;
		

	}


}