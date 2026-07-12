public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
   long now = System.currentTimeMillis();
		
   float progress = (float) (now - startTime) / RUN_TIME;
		
   linePoint = new Point(getWidth() / 2, Math.round(getHeight() * (progress < 0.5f ? progress * 2 : 0)));
		   if(progress > 1f)  {
		
       ((Timer)e.getSource()).stop();
			
       linePoint = ballPoint = null;
			
   
		} else if(progress > 0.5f)  {
		
       linePoint.y = getHeight() - (Math.round(getHeight() * (progress * 2)) - getHeight());
			
       ballPoint.y = linePoint.y;
			
   
		}
   repaint();
		

	}


}