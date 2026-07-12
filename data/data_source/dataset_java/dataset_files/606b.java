public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    long duration = System.currentTimeMillis() - startTime;
		
    float progress = (float) duration / (float) RUN_TIME;
		
    linePoint = new Point();
		
    linePoint.x = getWidth() / 2;
		
    if (progress<0.5f)
     {
		
        linePoint.y = (int) (getHeight() * progress * 2);
			
    
		}
    else
     {
		
        if (progress>1f)
         {
			
            progress=1f;
				
            ((Timer) e.getSource()).stop();
				
            linePoint=null;
				
            ballPoint=null;
				
        
			}
        else
         {
			
            int height = (int) (getHeight() * (progress-0.5f) * 2);
				
            linePoint.y = getHeight() - height;
				
            ballPoint.y = linePoint.y;
				
        
			}
    
		}
    repaint();
		

	}


}