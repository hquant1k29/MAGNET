public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    long duration = System.currentTimeMillis () - startTime;
		
    float progress = (float) duration / (float) RUN_TIME;
		
    linePoint = new Point ();
		
    linePoint.x = getWidth () / 2;
		
    if (progress<0.5f)  {
		
        linePoint.y = (int) (progress * getHeight());
			
    
		} else  {
		
        if (progress>1f)  {
			
            progress = 1f;
				
            linePoint = null;
				
            ballPoint = null;
				
            ((Timer) e.getSource ()).stop ();
				
        
			} else  {
			
            linePoint.y = getHeight() - (int) ((progress-0.5f) * getHeight());
				
            ballPoint.y = linePoint.y;
				
        
			}
    
		}
    repaint ();
		

	} 


}