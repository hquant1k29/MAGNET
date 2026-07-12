public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int count[] = new int[128];
		
    for (char ch : test.toCharArray())
        count[ch]++;
		
    System.out.printf ("A: %d\nO: %d\nSpace: %d\nDot: %d", count['A']+count['a'], count['O']+count['o'], count[' '], count['.']);
		

	}


}