public class r11 {



    public static void main(String[] args) {



        try {







            Scanner input=new Scanner(new File(args[0]));



            PrintWriter output=new PrintWriter(args[1]) ;



            int casenumber = input.nextInt();



            for(int i=0;i<casenumber;i++){



                int R = input.nextInt(),C=input.nextInt(),W=input.nextInt(),count=0;



                if(C%W == 0)



                    count=(R-1)*(C/W)+C/W+W-1;



                else



                    count=(R-1)*(C/W)+C/W+W;



                output.println("Case #"+(i+1)+": "+count);



            }



            output.flush();



        }catch(FileNotFoundException e){}







    }



}
