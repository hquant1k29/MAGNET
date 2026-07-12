public class GPTCloneBench  {

static String encrypt (String data)  {
	
    String returned = new String ("");
		
    for (char h : data.toCharArray ())  {
		
        switch (h)  {
			
            case 'a':
                returned += "a', 'c";
				
                break;
				
            case 'b':
                returned += "d";
				
                break;
				
            case 'c':
                returned += "e";
				
                break;
				
            case 'd':
                returned += "f";
				
                break;
				
            case 'e':
                returned += "g";
				
                break;
				
            case 'f':
                returned += "h";
				
                break;
				
            case 'g':
                returned += "i";
				
                break;
				
            case 'h':
                returned += "j";
				
                break;
				
            case 'i':
                returned += "k";
				
                break;
				
            case 'j':
                returned += "l";
				
                break;
				
            case 'k':
                returned += "m";
				
                break;
				
            case 'l':
                returned += "n";
				
                break;
				
            case 'm':
                returned += "o";
				
                break;
				
            case 'n':
                returned += "p";
				
                break;
				
            case 'o':
                returned += "q";
				
                break;
				
            case 'p':
                returned += "r";
				
                break;
				
            case 'q':
                returned += "s";
				
                break;
				
            case 'r':
                returned += "t";
				
                break;
				
            case 's':
                returned += "u";
				
                break;
				
            case 't':
                returned += "v";
				
                break;
				
            case 'u':
                returned += "w";
				
                break;
				
            case 'v':
                returned += "x";
				
                break;
				
            case 'w':
                returned += "y";
				
                break;
				
            case 'x':
                returned += "z";
				
                break;
				
            case 'y':
                returned += "a";
				
                break;
				
            case 'z':
                returned += "b";
				
                break;
				
        
			}
    
		}
    return returned;
		

	}


}