public class GPTCloneBench  {

private String getContactName (Context context, String number)  {
	
    String name = null;
		
    String[] projection = new String[]  {
		ContactsContract.PhoneLookup.DISPLAY_NAME, ContactsContract.PhoneLookup._ID
		};
    Uri contactUri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(number));
		
    Cursor cursor = context.getContentResolver().query(contactUri, projection, null, null, null);
		
    if (cursor != null)  {
		
        if (cursor.moveToFirst())  {
			
            name = cursor.getString(cursor.getColumnIndex(ContactsContract.PhoneLookup.DISPLAY_NAME));
				
            System.out.println("Started uploadcontactphoto: Contact Found @ " + number);
				
            System.out.println("Started uploadcontactphoto: Contact name  = " + name);
				
        
			} else  {
			
            System.out.println("Contact Not Found @ " + number);
				
        
			}
        cursor.close();
			
    
		}
    return name;
		

	}


}