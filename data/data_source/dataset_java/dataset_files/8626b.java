public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setColor(Color.blue);
		
    g2.fillRect(150, 125, 200, 100);
		
    g2.clearRect(0, 0, 25, 25);
		
    g2.dispose();
		

	}


}