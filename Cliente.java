import java.net.*;
import java.io.*;
import java.util.*;

public class Cliente
{
    public static void main (String[] args)
    {
        if (args.length==0 || args.length%3!=0)
        { System.err.println("Uso: java Cliente IP porta percentual [IP porta percentual ...]"); return; }
        int n=args.length/3;
        int[] percentuais=new int[n], portas=new int[n];
        Parceiro[] servidores=new Parceiro[n];
        try
        {
            int total=0;
            for (int i=0; i<n; i++)
            {
                portas[i]=Integer.parseInt(args[3*i+1]);
                percentuais[i]=Integer.parseInt(args[3*i+2]);
                if (portas[i]<1 || portas[i]>65535 || percentuais[i]<1 || percentuais[i]>100)
                    throw new Exception("Porta ou percentual invalido");
                total+=percentuais[i];
            }
            if (total!=100) throw new Exception("Percentuais devem somar 100");
            System.out.print("Tamanho do vetor? ");
            int tamanho=Teclado.getUmInt();
            if (tamanho<1) throw new Exception("Tamanho invalido");
            byte[] vetor=new byte[tamanho];
            System.out.print("[D]igitar ou [A]leatorio? ");
            char opcao=Character.toUpperCase(Teclado.getUmChar());
            if (opcao!='D' && opcao!='A') throw new Exception("Opcao invalida");
            if (opcao=='A') new Random().nextBytes(vetor);
            else for (int i=0; i<tamanho; i++) { System.out.print("Valor "+i+": "); vetor[i]=Teclado.getUmByte(); }
            for (int i=0; i<n; i++)
            {
                Socket conexao=new Socket(args[3*i],portas[i]);
                ObjectOutputStream transmissor=new ObjectOutputStream(conexao.getOutputStream());
                ObjectInputStream receptor=new ObjectInputStream(conexao.getInputStream());
                servidores[i]=new Parceiro(conexao,receptor,transmissor);
            }
            long inicioTempo=System.nanoTime();
            byte[][] partes=new byte[n][];
            ConversaComTrabalhador[] conversas=new ConversaComTrabalhador[n];
            int inicio=0, acumulado=0;
            for (int i=0; i<n; i++)
            {
                acumulado+=percentuais[i];
                int fim=(int)((long)tamanho*acumulado/100);
                byte[] parte=new byte[fim-inicio];
                System.arraycopy(vetor,inicio,parte,0,parte.length);
                System.out.println("Servidor "+(i+1)+": "+parte.length+" elementos");
                conversas[i]=new ConversaComTrabalhador(servidores[i],new PedidoDeOrdenacao(parte));
                conversas[i].start(); inicio=fim;
            }
            for (int i=0; i<n; i++)
            {
                conversas[i].join(); partes[i]=conversas[i].getResultado();
                if (partes[i]==null) throw new Exception("Ordenacao falhou");
            }
            while (partes.length>1)
            {
                conversas=new ConversaComTrabalhador[partes.length/2];
                byte[][] novas=new byte[(partes.length+1)/2][];
                for (int i=0; i<conversas.length; i++)
                {
                    conversas[i]=new ConversaComTrabalhador(servidores[i],new PedidoDeMergeamento(partes[2*i],partes[2*i+1]));
                    conversas[i].start();
                }
                for (int i=0; i<conversas.length; i++)
                {
                    conversas[i].join(); novas[i]=conversas[i].getResultado();
                    if (novas[i]==null) throw new Exception("Mergeamento falhou");
                }
                if (partes.length%2!=0) novas[novas.length-1]=partes[partes.length-1];
                partes=novas;
            }
            double tempo=(System.nanoTime()-inicioTempo)/1000000.0;
            System.out.println("Tempo: "+tempo+" ms");
            do
            {
                System.out.print("[I]mprimir vetor ordenado ou [T]erminar? ");
                opcao=Character.toUpperCase(Teclado.getUmChar());
                if (opcao=='I') System.out.println(Arrays.toString(partes[0]));
            } while (opcao!='T');
        }
        catch (Exception erro) { System.err.println(erro.getMessage()); }
        finally
        {
            for (Parceiro servidor:servidores)
                if (servidor!=null)
                {
                    try { servidor.receba(new PedidoParaSair()); } catch (Exception erro) {}
                    try { servidor.adeus(); } catch (Exception erro) {}
                }
        }
    }
}
