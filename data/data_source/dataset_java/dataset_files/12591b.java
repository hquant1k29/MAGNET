public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set < Integer > set = new ConcurrentSkipListSet<>();
		
    int sum1 = IntStream.range(0, X+1).sum();
		
    AtomicInteger sum2 = new AtomicInteger();
		
    AtomicInteger i = new AtomicInteger();
		
    Arrays.stream(A).boxed().forEach(a ->  {
		
        if (!set.contains(a))  {
			
            sum2.addAndGet(a);
				
            set.add(a);
				
        
			}
        i.incrementAndGet();
			
    
		});
		
    return sum1 == sum2.get() ? i.get() : -1;
		

	}


}