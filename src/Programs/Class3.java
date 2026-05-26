package Programs;

public class Class3 {

	public static void main(String[] args) 
	{
		String c="RAM IS GOOD BOY BECAUSE OF his name";
		String b[]=c.split(" ");
		String rev="";
		for(int q=b.length-1;q>=0;q--)
		{
			rev=rev+b[q]+" ";
		}
		System.out.println(rev);
	}

}
