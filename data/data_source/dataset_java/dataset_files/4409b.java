public class GPTCloneBench  {

 public void run ()  {
	JMenuBar menuBar = new JMenuBar();
		
    JMenu mainMenu = new JMenu("A regular menu");
		
    mainMenu.add(new JMenuItem("Menu item"));
		
    JMenu gridMenu = new JMenu("Grid Menu");
		
    gridMenu.getPopupMenu().setLayout(new GridLayout(2,2));
		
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