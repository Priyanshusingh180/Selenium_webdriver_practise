package day22;

@FunctionalInterface
interface Myinterface
{
	double getPiValue();
}

public class FunInter {

	public static void main(String[] args) {
		
		Myinterface ref;
		ref = () -> 3.1415;
		System.out.println("Value of pi = "+ ref.getPiValue());

	}

}
