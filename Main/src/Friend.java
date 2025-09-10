public class Friend {

    static int numOfFriends;
    String name;
    Friend(String name){
        this.name = name;
        numOfFriends++;
    }
    static void showfriends(){
        System.out.println("You have "+ numOfFriends+ " total friends");
    }
}
