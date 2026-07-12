public class GPTCloneBench  {

 public synchronized void invoke()  {
	
        if (!this.infinite && this.repeatCounter > 0)  {
		
            for (int i = this.repeatCounter;
			 i > 0;
			 i--)  {
			
                this.command.run();
				
            
			}
        
		} else if (this.infinite)  {
		
            while (this.infinite)  {
			
                this.command.run();
				
            
			}
        
		} else  {
		
            this.control.cancel(false);
			
        
		}

	}


}