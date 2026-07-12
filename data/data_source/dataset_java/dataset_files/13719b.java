public class GPTCloneBench  {

 public void paintComponent (Graphics g)  {
	
    super.paintComponent (g);
		
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint (RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    gg.setFont(new Font("Sans Serif", Font.BOLD, 30));
		
    gg.drawString("Play Time (s)", 100, 100);
		 

	}


}