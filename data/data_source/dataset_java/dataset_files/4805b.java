public class GPTCloneBench  {

 static String encrypt (String data)  {
	
    String returned = new String ("");
		
    for (char h : data.toCharArray ())  {
		
        if (h == 'a') returned += " b', 'd";
			
        if (h == 'b') returned += "e";
			
        if (h == 'c') returned += "f";
			
        if (h == 'd') returned += "g";
			
        if (h == 'e') returned += "h";
			
        if (h == 'f') returned += "i";
			
        if (h == 'g') returned += "j";
			
        if (h == 'h') returned += "k";
			
        if (h == 'i') returned += "l";
			
        if (h == 'j') returned += "m";
			
        if (h == 'k') returned += "n";
			
        if (h == 'l') returned += "o";
			
        if (h == 'm') returned += "p";
			
        if (h == 'n') returned += "q";
			
        if (h == 'o') returned += "r";
			
        if (h == 'p') returned += "s";
			
        if (h == 'q') returned += "t";
			
        if (h == 'r') returned += "u";
			
        if (h == 's') returned += "v";
			
        if (h == 't') returned += "w";
			
        if (h == 'u') returned += "x";
			
        if (h == 'v') returned += "y";
			
        if (h == 'w') returned += "z";
			
        if (h == 'x') returned += "a";
			
        if (h == 'y') returned += "c";
			
        if (h == 'z') returned += "b";
			
    
		}
    return returned;
		

	}


}