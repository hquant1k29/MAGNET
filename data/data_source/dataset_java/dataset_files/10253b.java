public class GPTCloneBench  {

 public synchronized void execute()  {
	
        if (this.infinite)  {
		
            while (this.infinite)  {
			
                this.command.run();
				
            
			}
        
		} else  {
		
            int repeatCounter = this.repeatCounter;
			
            while (repeatCounter-- > 0)  {
			
                this.command.run();
				
            
			}
            this.control.cancel(false);
			
        
		}

	}


}