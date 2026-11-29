public class OrdenacaoParalela
{
    public static byte[] ordene (byte[] vetor) throws InterruptedException
    {
        if (vetor.length<=1) return vetor;
        int n=Math.min(vetor.length,Math.max(1,Runtime.getRuntime().availableProcessors()-1));
        Ordenadora[] threads=new Ordenadora[n];
        byte[][] partes=new byte[n][];
        for (int i=0; i<n; i++)
        {
            int inicio=(int)((long)i*vetor.length/n);
            int fim=(int)((long)(i+1)*vetor.length/n);
            byte[] parte=new byte[fim-inicio];
            System.arraycopy(vetor,inicio,parte,0,parte.length);
            threads[i]=new Ordenadora(parte);
            threads[i].start();
        }
        for (int i=0; i<n; i++)
        { threads[i].join(); partes[i]=threads[i].getResultado(); }
        while (partes.length>1)
        {
            Misturadora[] misturadoras=new Misturadora[partes.length/2];
            byte[][] novas=new byte[(partes.length+1)/2][];
            for (int i=0; i<misturadoras.length; i++)
            { misturadoras[i]=new Misturadora(partes[2*i],partes[2*i+1]); misturadoras[i].start(); }
            for (int i=0; i<misturadoras.length; i++)
            { misturadoras[i].join(); novas[i]=misturadoras[i].getResultado(); }
            if (partes.length%2!=0) novas[novas.length-1]=partes[partes.length-1];
            partes=novas;
        }
        return partes[0];
    }
}
