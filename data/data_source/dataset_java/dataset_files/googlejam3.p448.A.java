class A



{



	public static void main(String arg[])



	{



		Scanner scan = new Scanner(System.in);



		int t = scan.nextInt(), r, c, w, ans;



		StringBuilder p = new StringBuilder();



		



		for (int no = 1; no <= t; no++)



		{



			r = scan.nextInt();



			c = scan.nextInt();



			w = scan.nextInt();



			ans = (w + c / w - 1) * r;



			if(c % w != 0)



				ans += 1;



			p.append(String.format("Case #%d: %d\n", no, ans));



		}



		System.out.print(p);



	}



}
