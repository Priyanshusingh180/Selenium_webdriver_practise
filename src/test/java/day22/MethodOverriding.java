package day22;

class A{
	void show()
	{
		System.out.println("a is called");
	}
}

class B extends class A
{
	@override
	void show()
	{
		System.out.println("b is called");
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		
		B a = new B();
		a.show();
	}

}
