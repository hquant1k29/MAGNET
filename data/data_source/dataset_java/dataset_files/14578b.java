public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    long duration = System.currentTimeMillis() - startTime;
		
    Timer timer = (Timer)e.getSource();
		
    float progress = duration / RUN_TIME;
		    if (progress > 1f)  {
		
        progress = 1f;
			
        timer.stop();
			
        linePoint = ballPoint = null;
			
    
		}
    else  {
		
        int halfWidth = getWidth() / 2;
			
        int height = getHeight();
			
        linePoint = new Point();
			
        linePoint.x = halfWidth;
			
        linePoint.y = Math.round(progress * 2 * height);
			
        if (progress > 0.5f)  {
			
            linePoint.y = height - linePoint.y + height;
				
            ballPoint.y = linePoint.y;
				
        
			}
    
		}
    repaint();
		

	}


}