public class GPTCloneBench  {

 public synchronized void execute()  {
	
        if (!this.infinite)  {
		
            while (this.repeatCounter > 0)  {
			
                this.command.run();
				
                this.repeatCounter--;
				
            
			}
            this.control.cancel(false);
			
        
		} else  {
		
            do  {
			
                this.command.run();
				
            
			} while (this.infinite);
			
        
		}

	}


}