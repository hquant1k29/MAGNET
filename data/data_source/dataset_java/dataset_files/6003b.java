public class GPTCloneBench  {

public void paintComponent (Graphics g)  {
	
    super.paintComponent (g);
		
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint (RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    String string = "Time (s)";
		
    FontMetrics metrics = g.getFontMetrics (new Font ("Arial", Font.PLAIN, 15));
		
    int height = metrics.getHeight ();
		
    drawRotate (gg, getWidth (), (getHeight () + metrics.stringWidth (string)) / 2, 270, string);
		

	}


}