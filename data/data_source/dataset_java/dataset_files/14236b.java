public class GPTCloneBench  {

public static boolean longerTF(boolean[] guess) {
	
    AtomicInteger count = new AtomicInteger();
		
    Arrays.stream(guess).forEach(b -> count.addAndGet(b ? 1 : -1));
		
    return count.get() >= 0;
		

	}


}