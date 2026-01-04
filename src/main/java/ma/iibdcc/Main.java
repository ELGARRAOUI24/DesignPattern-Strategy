package ma.iibdcc;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Context context = new Context();
        Scanner scanner = new Scanner(System.in);
        Map<String,Strategy> strategyMap = new HashMap<>();
        Strategy strategy;
        while(true){
            try {

                System.out.print("Enter numéro strategy: ");
                String str = scanner.nextLine();
                strategy = strategyMap.get(str);
                if (strategy == null) {
                    System.out.println("Création d'une nouvelle strategyImpl" + str);
                    strategy = (Strategy) Class.forName("ma.iibdcc.StrategyImpl" + str).getConstructor().newInstance();
                    strategyMap.put(str, strategy);
                }
                context.setStrategy(strategy);
                context.effectuerOperation();
            }catch (Exception e){
                System.out.println("Strategy not found !");
                continue;
            }
        }
    }
}