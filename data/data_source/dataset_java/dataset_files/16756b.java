public class GPTCloneBench  {

public synchronized void run()  {
	
    int next = sequencer.getAndIncrement();
		
    integers[next-1] = integers[next-1] + 1;
		

	}


}