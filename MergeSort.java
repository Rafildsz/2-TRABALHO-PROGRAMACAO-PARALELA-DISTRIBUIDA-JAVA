public class MergeSort
{
    public static byte[] misture (byte[] a, byte[] b)
    {
        byte[] c = new byte[a.length+b.length];
        int i=0, j=0, k=0;
        while (i<a.length && j<b.length)
            if (a[i]<=b[j]) c[k++]=a[i++];
            else c[k++]=b[j++];
        while (i<a.length) c[k++]=a[i++];
        while (j<b.length) c[k++]=b[j++];
        return c;
    }
    public static byte[] ordene (byte[] vetor)
    {
        if (vetor.length<=1) return vetor;
        int meio=vetor.length/2;
        byte[] a=new byte[meio], b=new byte[vetor.length-meio];
        System.arraycopy(vetor,0,a,0,a.length);
        System.arraycopy(vetor,meio,b,0,b.length);
        return misture(ordene(a),ordene(b));
    }
}
