public class GPTCloneBench  {

 public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    gg.setFont(new Font("Verdana", Font.PLAIN, 18));
		
    gg.drawString("Duration (s)", getWidth()/2, getHeight()/2);
		

	}


}