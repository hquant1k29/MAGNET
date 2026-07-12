public class GPTCloneBench  {

          public void run ()  {
	
                Container gui = WhiteSpace.getGui ();
		
                JFrame f = new JFrame ("White (OK Red) Space");
		
                f.add (gui);
		
                f.setDefaultCloseOperation (WindowConstants.EXIT_ON_CLOSE);
		
                f.setLocationByPlatform (true);
		
                f.setSize(960,540);
		
                f.setResizable (false);
		
                f.setVisible(true);
		

	}


}