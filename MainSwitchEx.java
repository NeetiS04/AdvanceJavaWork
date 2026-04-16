package all;

public class MainSwitchEx {
    public static void main(String[] args) {
        int day =1;
        String result=switch(day){
            case 1,7,5 -> {
                System.out.println("This is 1,7 and 5 case");
                yield "Monday";
            }
            case 2,4,3 -> "Tuesday";
            default ->"No Day";
        };
        System.out.println(result);
    }
}

 
