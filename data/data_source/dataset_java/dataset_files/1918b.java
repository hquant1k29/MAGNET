public class GPTCloneBench  {

           public void run ()  {
	
                Container gui = WhiteSpace.getGui();
		
                JFrame f = new JFrame("White (OK Red) Space");
		
                f.add(gui);
		
                f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
                f.setLocationByPlatform (true);
		
                f.setResizable (true);
		
                f.pack();
		
                f.setVisible (true);
		

	}


}