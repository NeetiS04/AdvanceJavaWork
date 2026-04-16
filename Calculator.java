package all;
class Sum {
    int num1, num2;
    Sum(){
        this(25,46);
    }
    Sum(int num1, int num2){
        this.num1=num1;
        this.num2=num2;
    }
    
    void getSum(){
        System.out.println("sum "+ (num1+num2));
    }
}

public class Calculator{
    public static void main(String[] args){
         Sum s1;
         s1 = new Sum();
         s1.getSum();
    } 
}
