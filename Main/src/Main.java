
public class Main {
    public static void main(String[] args) {

        //Static = makes a variable or method belong to the class
        // -       rather than to any specific object
        //         Commonly used for utility methods or shared resources

        Friend friend1 = new Friend("Baverline");
        Friend friend2 = new Friend("Ashely");
        //System.out.println(Friend.numOfFriends);
        Friend.showfriends();

    }

}