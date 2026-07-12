public class GPTCloneBench  {

public void execute(int loop_count)  {
	
    System.out.print(loop_count);
		
    if(loop_count > 0)  {
		
        System.out.println("tac");
			
        execute (--loop_count);
			
    
		}
	}


}