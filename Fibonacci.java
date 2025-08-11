public class Fibonacci {
    public static void main(String[] args) {
        System.out.println(fib(0));
    }
    static int fib(int val){
      if(val==1){
          return 1;
      }else if(val==0){
          return 0;
      }
     return fib(val-1) + fib(val-2) ;
    }
}
