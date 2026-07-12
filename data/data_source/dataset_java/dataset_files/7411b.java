public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if(requestCode == CAPTURE_PHOTO) {
		
        try  {
			
            Bitmap bitmapPhoto = BitmapFactory.decodeFile(photoDir+"photo.jpg");
				
            imgPhoto.setImageBitmap(bitmapPhoto);
				
        
			} catch (Exception exception) {
			
            exception.printStackTrace();
				
        
			}
    
		}

	}


}