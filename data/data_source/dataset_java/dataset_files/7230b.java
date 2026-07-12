public class GPTCloneBench  {

public void run()  {
	
    int next = sequencer.updateAndGet(i -> i + 1);
		
    integers[next - 1]++;
		

	}


}