public class GPTCloneBench  {

 public synchronized void launch()  {
	
        if (!this.infinite)  {
		
            int counter = this.repeatCounter;
			
            while (counter > 0)  {
			
                this.command.run();
				
                counter--;
				
            
			}
            this.control.cancel(false);
			
        
		} else  {
		
            do  {
			
                this.command.run();
				
            
			} while (this.infinite);
			
        
		}

	}


}