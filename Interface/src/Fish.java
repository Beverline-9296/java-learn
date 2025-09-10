public class Fish implements Prey,Preditor{

    @Override
    public void hunt(){
        System.out.println(" The Fish is Hunting");
    }

    public void flee(){
        System.out.println("The Fish is swimming away");
    }
}
