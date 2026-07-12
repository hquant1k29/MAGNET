public class GPTCloneBench  {

 public synchronized void run()  {
	
        if (this.infinite)  {
		
            for (;
			 this.infinite;
			 )
                this.command.run();
			
        
		} else  {
		
            if (this.repeatCounter > 0)  {
			
                this.command.run();
				
                this.repeatCounter--;
				
            
			} else  {
			
                this.control.cancel(false);
				
            
			}
        
		}

	}


}