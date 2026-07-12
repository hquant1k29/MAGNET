public class GPTCloneBench  {

 public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    gg.setFont(new Font("Georgia", Font.BOLD, 24));
		
    gg.drawString("Seconds Passed", getWidth()/2, getHeight()/2);
		

	}


}