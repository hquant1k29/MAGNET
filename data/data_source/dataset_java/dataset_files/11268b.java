public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    changeCellStyle(styleNew, styleOld);
		
    appendStyleToMap(hash, styleNew);
		

	}


}