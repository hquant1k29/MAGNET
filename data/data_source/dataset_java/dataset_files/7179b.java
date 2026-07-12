public class GPTCloneBench  {

public void paintComponent (Graphics g)  {
	
    super.paintComponent (g);
		
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint (RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		
    Font font = new Font ("Comic Sans MS", Font.BOLD, 20);
		
    String string = "Elapsed Time";
		
    gg.setFont (font);
		
    gg.drawString(string, this.getWidth()/2, this.getHeight()/2);
		

	}


}