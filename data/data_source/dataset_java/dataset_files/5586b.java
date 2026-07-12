public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Multiset < String > wordsMultiset = HashMultiset.create ();
		
    wordsMultiset.add ("A", 3);
		
    wordsMultiset.add ("B", 4);
		
    wordsMultiset.add ("C", 2);
		
    for (Entry < String > string : wordsMultiset.entrySet ())  {
		
        if (! string.getElement ().isEmpty ()) output += string.getCount () + "" + string.getElement ();
			
    
		}
    System.out.println (output);
		

	}


}