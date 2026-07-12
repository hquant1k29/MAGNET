public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    linePoint = new Point();
		
    linePoint.x = getWidth() / 2;
		
    timer = (Timer)e.getSource();
		
    long timeElapsed = System.currentTimeMillis() - startTime;
		
    float progress = timeElapsed / RUN_TIME;
		    switch (progress > 1 ? 2 : progress < 0.5f ? 0 : 1)  {
		
        case 0: linePoint.y = Math.round(getHeight() * progress * 2);
			 break;
			
        case 1:
            linePoint.y = getHeight() - Math.round(getHeight() * progress * 2 - getHeight());
			
            ballPoint.y = linePoint.y;
			
            break;
			
        case 2:
            progress = 1;
			
            timer.stop();
			
            linePoint = ballPoint = null;
			
            break;
			
    
		}
    repaint();
		

	}


}