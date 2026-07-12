public class GPTCloneBench  {

 private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = new XSSFFont(fontOld.getBoldweight(), fontOld.getCharSet(), fontOld.getColor(), fontOld.getFontName(), fontOld.getFontHeight(), fontOld.getItalic(), fontOld.getStrikeout(), fontOld.getTypeOffset(), fontOld.getUnderline());
		
    return fontNew;
		

	}


}