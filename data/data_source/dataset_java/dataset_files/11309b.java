public class GPTCloneBench  {

public void run()  {
	
    AtomicInteger next = new AtomicInteger(sequencer.getAndIncrement());
		
    int index = next.get() - 1;
		
    integers[index]++;
		

	}


}