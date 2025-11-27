package h3;
public class H3_main{
    public static void main(String[] args){
        int[] a={2,2,1,3};
        int[] b={3,2,2,1};
        if(compareArraysVal(a,b)){
            System.out.println("yay");
        }
    }
    public static boolean compareArraysVal(int[] a,int[] b){
        if(a.length!=b.length){
            return false;
        }
        int[] copya=sortArray(a);
        int[] copyb=sortArray(b);
        for(int i=copya.length-1;i>=0;i--){
            if(copya[i]!=copyb[i]){
                return false;
            }
        }
        return true;
    }
    public static int[] sortArray(int[]a){
        boolean unsorted=true;
        while(unsorted){
            boolean changed=false;
            for(int i=a.length-1;i>0;i--){
                if(a[i]<a[i-1]){
                    int save=a[i];
                    a[i]=a[i-1];
                    a[i-1]=save;
                    changed=true;
                }
            }
            if(!changed){
                unsorted=false;
            }
        }
        return a;
    }
}