public class ConversaComTrabalhador extends Thread
{
    private Parceiro servidor;
    private Comunicado pedido;
    private byte[] resultado;
    public ConversaComTrabalhador (Parceiro servidor, Comunicado pedido)
    { this.servidor=servidor; this.pedido=pedido; }
    public void run ()
    {
        try
        {
            this.servidor.receba(this.pedido);
            Comunicado resposta=this.servidor.envie();
            if (resposta instanceof ComunicadoDeDesligamento) throw new Exception("Servidor desativado");
            if (!(this.pedido instanceof PedidoDeOrdenacao && resposta instanceof OrdenacaoPronta) &&
                !(this.pedido instanceof PedidoDeMergeamento && resposta instanceof MergeamentoPronto))
                throw new Exception("Resposta invalida");
            this.servidor.receba(new PedidoDeResultado());
            resposta=this.servidor.envie();
            if (resposta instanceof Resultado) this.resultado=((Resultado)resposta).getVetor();
        }
        catch (Exception erro) { System.err.println("Falha na comunicacao: "+erro.getMessage()); }
    }
    public byte[] getResultado () { return this.resultado; }
}
