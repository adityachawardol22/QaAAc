package Programs;

public class Class4 
{
	private String aname;
	private int age;
	
	public void setNewName(String aname)
	{
		this.aname=aname;
	}
	public String getNewName()
	{
		return aname;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
	public int getAge()
	{
		return age;
	}

	public static void main(String[] args) 
	{
		Class4 rv = new Class4();
		rv.setNewName("GAndu");
		System.out.println(rv.getNewName());
		rv.setAge(90);
		System.out.println(rv.getAge());

	}

}
