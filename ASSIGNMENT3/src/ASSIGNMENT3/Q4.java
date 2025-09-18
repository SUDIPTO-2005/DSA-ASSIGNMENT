package ASSIGNMENT3;
class Box<T1,T2>{
	T1 var1;
	T2 var2;
	Box(T1 var1,T2 var2){
		this.var1=var1;
		this.var2=var2;
	}
	void display() {
		System.out.println("the first variable"+var1);
		System.out.println("the second variable "+var2);
	}
	
}
public class Q4 {
	public static void main(String[] args) {
		Box<Integer,String> obj1=new Box<Integer,String>(1996,"ITER");
		obj1.display();
		Box<Integer,Integer> obj2=new Box<Integer,Integer>(1996,2025);
		obj2.display();
		Box<Double,Double> obj3=new Box<Double,Double>(1.9,20.25);
		obj3.display();
	}
}
