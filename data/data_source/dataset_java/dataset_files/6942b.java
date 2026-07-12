public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        StorageHelper storageHelper = new StorageHelper(this);
			
        storageHelper.insertData(data.getData().toString());
			
        storageHelper.close ();
			
    
		}

	}


}