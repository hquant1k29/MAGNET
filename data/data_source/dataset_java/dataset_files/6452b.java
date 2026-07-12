public class GPTCloneBench  {

 public synchronized void execute()  {
	
        if (!this.infinite)  {
		
            for (int i = 0;
			 i < this.repeatCounter && i > 0;
			 i--)  {
			
                this.command.run();
				
            
			}
            this.control.cancel(false);
			
        
		} else  {
		
            while (this.infinite)  {
			
                this.command.run();
				
            
			}
        
		}

	}


}