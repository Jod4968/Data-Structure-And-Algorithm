package Recursion;

public class Factorial {
    public static void main(String[] args) {
        int n=59;
        System.out.print(sum(n));
    }

//Factoriall
    static int fact(int n){
        if(n<2){return 1;}
        return n*fact(n-1);
    }


//Sum of digits

static int sum(int n){
    if(n<=0){return 0;}
    else{
       return n%10+sum(n/10);
    }
}
}