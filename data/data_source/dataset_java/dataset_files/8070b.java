public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
int maxX = scrn.width - dialog.getWidth ();
		
    int maxY = scrn.height - dialog.getHeight ();
		
    double step = 0.3;
		
    if (x < maxX && y < maxY)  {
		        
        x = (int) (x + step);
			
        y = (int) (y + step);
			
        dialog.setLocation (x, y);
			
    
		} else  {
		
        point ++;
			
        ((Timer) e.getSource ()).stop ();
			
    
		}

	}


}