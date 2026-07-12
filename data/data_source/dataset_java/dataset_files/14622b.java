public class GPTCloneBench  {

public void run()  {
	
    performAction("locked first lock", true, () -> first.lock());
		
    performAction("attempting to lock second lock", false, () -> second.lock());
		

	}


}