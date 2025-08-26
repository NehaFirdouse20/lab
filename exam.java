class exam
{
public void sum(intx,inty)
}
system.out.println("sum="+(x+y));
}
public void sub(intx,inty)
{
system.out.println("sub="+(x-y));
}
}
class B extends A
{
public void mult(intx,inty)
{
system.out.println("multi="+(x*Y));
}
}
class inherit
{
public static void main (string args[])
{
obj=new b();
obj.mult(5,8);
obj.sub(8,5);
obj.sum(5,8);
}
}
