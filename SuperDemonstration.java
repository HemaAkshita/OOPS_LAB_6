
class SuperDemonstration
{
	public static void main (String[] args) throws java.lang.Exception
	{
		B b = new B(11, 25.8, 56.7);
        b.accessSuperMember();
	}
}

class A
{
    int age;
    A()
    {
        age = 9;
    }
    
    A(int age)
    {
        this.age = age;
    }
}

class B extends A
{
    B(int age, double height, double weight)
    {
        super();
        //super(age); --> To call parameterised constructor of super class A
    }
    
    
    void accessSuperMember()
    {
        System.out.println(super.age);
    }
    
}