package tree;

import java.util.*;

/**
 * @author sarvo on 3/9/21.
 */

public class KillProcess {

    public List<Integer> killProcess(List<Integer> processIds, List<Integer> parentProcessIds, int kill) {

        // key: parent, value: children
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < parentProcessIds.size(); i++) {
            if (parentProcessIds.get(i) > 0) {
                List<Integer> list = map.getOrDefault(parentProcessIds.get(i), new ArrayList<>());
                list.add(processIds.get(i));
                map.put(parentProcessIds.get(i), list);
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        queue.add(kill);

        while (!queue.isEmpty()) {
            int val = queue.poll();
            result.add(val);

            if (map.containsKey(val)) {
                queue.addAll(map.get(val));
            }
        }

        return result;
    }
}
