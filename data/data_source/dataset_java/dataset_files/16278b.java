public class GPTCloneBench  {

 public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    gg.setFont(new Font("Monospaced", Font.ITALIC, 25));
		
    gg.drawString("Time Passed", getWidth()/2, getHeight()/2);
		

	}


}