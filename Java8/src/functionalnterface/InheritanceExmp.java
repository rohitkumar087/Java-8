package functionalnterface;

/*
 * A functional interface CAN extend another interface
 * ONLY IF the total number of abstract methods = 1
 */
@FunctionalInterface
public interface InheritanceExmp {
	public void sayHello();
}

@FunctionalInterface
interface child extends InheritanceExmp{
	
	default void m1() {
		System.out.println("m1");
	}
	
	static void m2() {
		System.out.println("m2");
	}
}
