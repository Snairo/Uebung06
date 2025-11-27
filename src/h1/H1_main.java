package h1;
public class H1_main{
    public static void main(String[] args){
        int[] test1={3,6,8,1};
        int[] test2={1,8,6,3};
        if(isMirrorArray(test1,test2)){
            System.out.println("yay");
        }
    }
    public static boolean isMirrorArray(int[] a,int[] b){
        int counter=0;
        for(int i=a.length-1;i>=0;i--){
            if(a[i]!=b[counter]){
                return false;
            }
            counter++;
        }
        return true;
    }
}