public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        DatabseConnector dbConnector = new DatabseConnector (this);
			
        dbConnector.insertData(data.getData().toString());
			
        dbConnector.close ();
			
    
		}

	}


}