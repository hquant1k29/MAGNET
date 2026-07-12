public class GPTCloneBench  {

 public void run ()  {
	JMenuBar menuBar = new JMenuBar();
		
    JMenu mainMenu = new JMenu("Main Menu");
		
    mainMenu.add(new JMenuItem("Option 1"));
		
    mainMenu.add(new JMenuItem("Option 2"));
		
    mainMenu.getPopupMenu().setLayout(new GridLayout(2,2));
		
    JMenu gridMenu = new JMenu("Grid Menu");
		
    gridMenu.add("Top Left");
		
    gridMenu.add("Top Right");
		
    gridMenu.add("Bottom Left");
		
    gridMenu.add("Bottom Right");
		
    mainMenu.add(gridMenu);
		
    menuBar.add(mainMenu);
		
    JFrame frame = new JFrame("Menus");
		
    frame.setJMenuBar(menuBar);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.pack();
		
    frame.setVisible(true);
		

	}


}