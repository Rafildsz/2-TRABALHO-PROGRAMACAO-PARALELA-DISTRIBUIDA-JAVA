public class Ordenadora extends Thread
{
    private byte[] vetor;
    private byte[] resultado;
    public Ordenadora (byte[] vetor)
    { this.vetor=vetor; }
    public void run () { this.resultado=MergeSort.ordene(this.vetor); }
    public byte[] getResultado () { return this.resultado; }
}
