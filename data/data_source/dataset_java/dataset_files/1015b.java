public class GPTCloneBench  {

@Override
protected void onActivityResult(int reqCode, int rslCode, Intent data)  {
	
    super.onActivityResult(reqCode, rslCode, data);
		
    if (reqCode == 0)  {
		
        try  {
			
            Bitmap cameraPhoto;
				
            cameraPhoto = BitmapFactory.decodeFile (myFilesDir + "/temp.jpg");
				
            Bitmap.createBitmap(cameraPhoto);
				
            ivPhoto.setImageBitmap(cameraPhoto);
				
        
			} catch (Exception err)  {
			
            err.printStackTrace();
				
        
			}
    
		}

	}


}