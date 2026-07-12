public class GPTCloneBench  {

 public void run()  {
	
	 ValidateRevalidateRepaint rVR = new ValidateRevalidateRepaint();
		
	 rVR.run();
		
	 if(rVR.validate()) {
		
	  rVR.repaint();
			
	 
		}

	}


}