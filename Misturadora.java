public class Misturadora extends Thread
{
    private byte[] a,b;
    private byte[] resultado;
    public Misturadora (byte[] a, byte[] b)
    { this.a=a; this.b=b; }
    public void run () { this.resultado=MergeSort.misture(this.a,this.b); }
    public byte[] getResultado () { return this.resultado; }
}
