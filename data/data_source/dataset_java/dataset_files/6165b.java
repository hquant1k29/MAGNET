public class GPTCloneBench  {

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if(requestCode == CAPTURE_IMAGE) {
		
        try {
			
            Bitmap photo = BitmapFactory.decodeFile(tempDirectory+"photo.jpg");
				
            imageView.setImageBitmap(photo);
				
        
			}catch (Exception e) {
			
            e.printStackTrace();
				
        
			}
    
		}

	}


}