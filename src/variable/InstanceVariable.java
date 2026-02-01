package variable;

public class InstanceVariable {
	public int rollNum;
	public String name;
	public int totalmarks;
	public int number;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InstanceVariable in = new InstanceVariable();
		in.rollNum = 100891;
		in.name = "Tanya";
		in.totalmarks = 480;
		in.number= 10012;
		System.out.println(in.rollNum);
		System.out.println(in.name);
		System.out.println(in.totalmarks);
		System.out.println(in.number);

	}

}
