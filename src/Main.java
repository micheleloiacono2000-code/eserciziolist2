import java.util.HashSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HashSet<Auto> autoTotali = metodoAuto();
        autoTotali.add(new Auto("opel"));
        autoTotali.removeIf(e -> e.getNome().equals("opel"));
        System.out.println(autoTotali);
        autoTotali.clear();
        System.out.println(autoTotali);
    }

    public static HashSet<Auto> metodoAuto() {
        HashSet<Auto> setAuto = new HashSet<>();
        setAuto.add(new Auto("Dacia"));
        setAuto.add(new Auto("volvo"));
        setAuto.add(new Auto("fiat"));
        setAuto.add(new Auto("Peugeot"));
        return setAuto;
    }

}