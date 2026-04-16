package all;
class Cal{
    void getSub(int num1,int num2){
        System.out.println("Substract ="+(num1-num2));

    }
}

public class Subtract {
    public static void main(String[] args) {
        
        Cal c1 = new Cal();
        c1.getSub(25,12);
    }
}
