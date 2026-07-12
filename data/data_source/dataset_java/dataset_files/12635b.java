public class GPTCloneBench  {

public void run()  {
	
    int next = sequencer.accumulateAndGet(1, (val, acc) -> val + acc) - 1;
		
    integers[next]++;
		

	}


}