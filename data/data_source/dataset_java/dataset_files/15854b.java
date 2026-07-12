public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    updateStyleAttributes(styleNew, styleOld);
		
    mapStyle(hash, styleNew);
		

	}


}