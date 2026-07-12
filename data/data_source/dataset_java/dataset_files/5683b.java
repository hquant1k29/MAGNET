public class GPTCloneBench  {

public void paintComponent (Graphics g)  {
	
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint (RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    Font font = new Font ("Arial", Font.PLAIN, 15);
		
    FontMetrics metrics = g.getFontMetrics (font);
		
    int height = metrics.getHeight ();
		
    gg.setFont (font);
		
    String string = "Time (s)";
		
    drawRotate (gg, getWidth (), (getHeight () + height) / 2, 270, string);
		

	}


}