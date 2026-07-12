public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setBackground(new Color(0, 0, 0, 0));
		
    g2.setColor(Color.orange);
		
    g2.fillRect(0, 0, 250, 250);
		
    g2.clearRect(0, 0, 125, 125);
		
    g2.dispose();
		

	}


}