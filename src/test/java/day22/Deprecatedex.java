package day22;

class c
{
	/**
	 * @deprecated
	 * explanation of why it was deprecated
	 */
	@Deprecated
	void show()
	{
		System.out.println("Hi");
	}
}


public class Deprecatedex {
	
	//@SuppresWarning("Deprecated");
	public static void main(String[] args) {
		
		c a = new c();
		a.show();

	}

}
