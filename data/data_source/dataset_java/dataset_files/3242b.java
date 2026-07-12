public class GPTCloneBench  {

 public synchronized void run()  {
	
        if (!this.infinite)  {
		
            if (this.repeatCounter > 0)  {
			
                this.command.run();
				
                this.repeatCounter--;
				
            
			} else  {
			
                this.control.cancel(false);
				
            
			}
        
		} else  {
		
            while (this.infinite)  {
			
                this.command.run();
				
            
			}
        
		}

	}


}