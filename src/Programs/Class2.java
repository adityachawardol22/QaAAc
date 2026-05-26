package Programs;

public class Class2 {

	public static void main(String[] args) {
		for (int i = 1; i <= 5; i++) {
			for (int j = 5; j > i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		String a = "Rahul";
		String b = "";
		for (int o = a.length() - 1; o >= 0; o--) {
			b = b + a.charAt(o);
		}
		System.out.println(b);

		String aa = "Rahul is a bad boy";
		String cc[] = aa.split(" ");
		String rev = "";
		for (int o = cc.length - 1; o >= 0; o--) {
			rev = rev + cc[o] + " ";
		}
		System.out.println(rev);
	}
}
