public class MainInter {
    interface Message{
        void displayMsg();
        default void displayMsg(String msg){
            System.out.println(msg);
        }
    }
    
    static void displayInfo(){
        System.out.println("This is dispaly info");
    }

    class DisplayMessage implements Message{
        @Override
        public void displayMsg() {
        }
    }

    public static void main(String[] args) {
        
    }
}
