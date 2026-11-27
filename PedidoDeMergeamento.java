public class PedidoDeMergeamento extends Comunicado
{
    private byte[] primeiro, segundo;
    public PedidoDeMergeamento (byte[] primeiro, byte[] segundo)
    { this.primeiro = primeiro; this.segundo = segundo; }
    public byte[] getPrimeiro () { return this.primeiro; }
    public byte[] getSegundo () { return this.segundo; }
}
