public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setBackground(new Color(0, 0, 0, 0));
		
    g2.setColor(new Color(123, 123, 123));
		
    g2.fillRect(0, 0, 300, 300);
		
    g2.clearRect(0, 0, 150, 150);
		
    g2.dispose();
		

	}


}