import java.util.Map;

public class Main {

    public static void main(String[] args) {
        String[] words = {"4", "4", "2", "1", "5", "5"};
        FrequencyCounter frequencyCounter = new FrequencyCounter();
        System.out.println(frequencyCounter.countFrequency(words));
    }

}
