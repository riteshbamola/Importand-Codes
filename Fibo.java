public class Fibo {
    
    static int fibonaci(int n){

        if(n==0)return 0;
        if(n==1)return 1;

        return (fibonaci(n-1) + fibonaci(n-2));

    }

    public static void main(String[] args) {
        System.out.println(fibonaci(6 ));
    }
}
