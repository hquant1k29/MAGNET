public class GPTCloneBench  {

public String nthShortWord (String [] words, int n)  {
	
    PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparing(String::length));
		
    pq.addAll(Arrays.asList(words));
		
    String word = "notFound";
		
    while(!pq.isEmpty() && n-- > 0)  {
		
        word = pq.poll();
			
        if(word.length() > 3) n++;
			
    
		}
    return word;
		

	}


}