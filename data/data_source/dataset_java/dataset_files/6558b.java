public class GPTCloneBench  {

public void run()  {
	
    int next = sequencer.get();
		
    sequencer.getAndAdd(1);
		
    integers[next - 1]++;
		

	}


}