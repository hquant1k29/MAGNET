public class GPTCloneBench  {

public int compare(String s1, String s2)  {
	
    String [] s1NameNumPair = s1.split (" ");
		
    String [] s2NameNumPair = s2.split (" ");
		
    int diff = Collator.getInstance().compare(s1NameNumPair[0], s2NameNumPair[0]);
		
    if (0 == diff)  {
		
        return Double.compare(Double.parseDouble(s1NameNumPair [1]), Double.parseDouble(s2NameNumPair [1]));
			
    
		}
    return diff;
		

	}


}