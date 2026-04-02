import java.util.HashMap;
import java.util.Map;

public class FrequencyCounter {

    public <T> Map<T, Integer> countFrequency(T[] array) {
        Map<T, Integer> frequencyMap = new HashMap<>();
        for (T element : array) {
            if (frequencyMap.containsKey(element)) {
                frequencyMap.put(element, frequencyMap.get(element) + 1);
            } else {
                frequencyMap.put(element, 1);
            }
        }
        return frequencyMap;
    }

}
