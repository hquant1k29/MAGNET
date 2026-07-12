public class GPTCloneBench  {

protected void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    setContentView (R.id.activity_main);
		
    Window window = this.getWindow ();
		
    window.addFlags (WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
		
    txtMessage = (TextView) findViewById (R.id.txtMesssage);
		
    Button buttonOne = (Button) findViewById (R.id.block1);
		
    Button buttonThree = (Button) findViewById (R.id.block3);
		
    Button buttonFive = (Button) findViewById (R.id.block5);
		
    buttonOne.setOnClickListener (this);
		
    buttonThree.setOnClickListener (this);
		
    buttonFive.setOnClickListener (this);
		

	}


}