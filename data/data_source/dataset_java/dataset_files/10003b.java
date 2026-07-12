public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g.setFont(new Font("TimesRoman", Font.BOLD, 20));
		
    g.drawString("Distance (feet)", 10, 20);
		

	}


}