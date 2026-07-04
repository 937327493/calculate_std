public class A implements Cloneable {
    public String a = new String("asd");

    @Override
    protected Object clone() throws CloneNotSupportedException {
        A clone = (A) super.clone();
        clone.a = new String(a);
        return clone;
    }

    public A copy() throws CloneNotSupportedException {
        return (A) clone();
    }
}
