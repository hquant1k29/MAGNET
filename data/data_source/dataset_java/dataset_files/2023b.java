public class GPTCloneBench  {

 private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont();
		
    fontNew.setWeight (fontOld.getBoldweight ());
		
    fontNew.setEncoding (fontOld.getCharSet ());
		
    fontNew.setColor (fontOld.getColor ());
		
    fontNew.setName (fontOld.getFontName ());
		
    fontNew.setSize (fontOld.getFontHeight ());
		
    fontNew.setItalic (fontOld.getItalic ());
		
    fontNew.setStrikeout (fontOld.getStrikeout ());
		
    fontNew.setVerticleAlign (fontOld.getTypeOffset ());
		
    fontNew.setUnderline (fontOld.getUnderline ());
		
    return fontNew;
		

	}


}