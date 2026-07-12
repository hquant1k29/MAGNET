public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    AtomicInteger count = new AtomicInteger();
		
    str.chars().forEach(ch ->  {
		
        if (ch == value) count.getAndIncrement();
			
    
		});
		
    System.out.println ("Number of Occurrence of " + value + " is:" + count.get());
		

	}


}