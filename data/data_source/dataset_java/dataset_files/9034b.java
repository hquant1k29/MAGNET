public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        DBHandler dbHandler = new DBHandler(this);
			
        dbHandler.insertData(data.getData().toString());
			
        dbHandler.close ();
			
    
		}

	}


}