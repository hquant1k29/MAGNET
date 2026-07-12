public class GPTCloneBench  {

          public void run ()  {
	
                Container gui = WhiteSpace.getGui();
		
                JFrame f = new JFrame("White (OK Red) Space");
		
                f.add(gui);
		
                f.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
		
                f.setLocationByPlatform (false);
		
                f.setLocation(400,200);
		
                f.setResizable (false);
		
                f.setSize(700,500);
		
                f.setVisible (true);
		

	}


}