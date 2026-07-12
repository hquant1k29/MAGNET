public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
	 int x = (int) (Math.random() * getWidth());
		
	 int y = (int) (Math.random() * getHeight());
		
	 int width = (int) (Math.random() * (getWidth()/5));
		 
	 int height = (int) (Math.random() * (getHeight()/5));
		 
	 if (x + width > getWidth())  {
		 
	     x = getWidth() - width;
			 
	 
		}
	 if (y + height > getHeight())  {
		 
	     y = getHeight() - height;
			
	 
		}
	 Color c = new Color((int) (Math.random() * 255), (int) (Math.random() * 255), (int) (Math.random() * 255));
		 
	 lstShapes.add(new MyTriangle(x, y, width, height, c));
		 
	 repaint();
		

	}


}