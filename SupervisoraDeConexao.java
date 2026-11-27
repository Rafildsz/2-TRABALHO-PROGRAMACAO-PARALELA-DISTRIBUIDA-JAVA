import java.io.*;
import java.net.*;
import java.util.*;

public class SupervisoraDeConexao extends Thread
{
    private Socket conexao;
    private ArrayList<Parceiro> usuarios;
    public SupervisoraDeConexao (Socket conexao, ArrayList<Parceiro> usuarios) throws Exception
    {
        if (conexao==null || usuarios==null) throw new Exception("Parametros ausentes");
        this.conexao=conexao; this.usuarios=usuarios;
    }
    public void run ()
    {
        Parceiro usuario=null;
        try
        {
            ObjectOutputStream transmissor=new ObjectOutputStream(this.conexao.getOutputStream());
            ObjectInputStream receptor=new ObjectInputStream(this.conexao.getInputStream());
            usuario=new Parceiro(this.conexao,receptor,transmissor);
            synchronized (this.usuarios) { this.usuarios.add(usuario); }
            byte[] resultado=null;
            for (;;)
            {
                Comunicado comunicado=usuario.envie();
                if (comunicado instanceof PedidoDeOrdenacao)
                {
                    resultado=OrdenacaoParalela.ordene(((PedidoDeOrdenacao)comunicado).getVetor());
                    usuario.receba(new OrdenacaoPronta());
                }
                else if (comunicado instanceof PedidoDeMergeamento)
                {
                    PedidoDeMergeamento pedido=(PedidoDeMergeamento)comunicado;
                    Misturadora m=new Misturadora(pedido.getPrimeiro(),pedido.getSegundo());
                    m.start(); m.join(); resultado=m.getResultado();
                    usuario.receba(new MergeamentoPronto());
                }
                else if (comunicado instanceof PedidoDeResultado && resultado!=null)
                    usuario.receba(new Resultado(resultado));
                else if (comunicado instanceof PedidoParaSair) break;
                else throw new Exception("Pedido invalido");
            }
        }
        catch (Exception erro) { System.err.println("Conexao encerrada: "+erro.getMessage()); }
        finally
        {
            synchronized (this.usuarios) { this.usuarios.remove(usuario); }
            try { if (usuario!=null) usuario.adeus(); else this.conexao.close(); }
            catch (Exception erro) {}
        }
    }
}
