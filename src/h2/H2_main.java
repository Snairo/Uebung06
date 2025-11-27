package h2;
public class H2_main{
    public static void main(String[] args){
        int[] a={1,2,3};
        int[] b={1,2,3};
        if(compareArrays(a,b)){
            System.out.println("yay");
        }
    }
    public static boolean compareArrays(int[] a,int[] b){
        if(a.length!=b.length){
            return false;
        }
        for(int i=a.length-1;i>=0;i--){
            if(a[i]!=b[i]){
                return false;
            }
        }
        return true;
    }
}