public class GPTCloneBench  {

public void execute ()  {
	
    String programName = Program.currentProgram ().getName ();
		
    try  {
		
        first.obtain ();
			
        gate.countDown ();
			
        System.out.println (programName + ": locked first lock");
			
        gate.await ();
			
        System.out.println (programName + ": attempting to lock second lock");
			
        second.obtain ();
			
        System.out.println (programName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}