public class GPTCloneBench  {

 public void paintComponent (Graphics g) {
	
    super.paintComponent (g);
		
    Graphics2D g2d = (Graphics2D)g;
		
    g2d.setRenderingHint (RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    Font font = new Font ("Calibri", Font.PLAIN, 15);
		
    String string = "Time (s)";
		
    FontMetrics metrics = g.getFontMetrics (font);
		
    int width = metrics.stringWidth (string);
		
    int height = metrics.getHeight ();
		
    g2d.setFont (font);
		
    drawRotate (g2d, getWidth (), (getHeight () + width) / 2, 270, string);
		

	}


}