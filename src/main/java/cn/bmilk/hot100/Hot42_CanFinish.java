package cn.bmilk.hot100;

import java.util.*;

public class Hot42_CanFinish {

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        Set<Integer> all = new HashSet<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> noDe = new HashSet<>();
        int count = 0;

        for (int[] ints : prerequisites){
            map.computeIfAbsent(ints[1], i ->new ArrayList<Integer>()).add(ints[0]);
            all.add(ints[0]);
            all.add(ints[1]);
            noDe.remove(ints[0]);
            noDe.add(ints[1]);
        }
        if(all.size() < numCourses || noDe.isEmpty()){
            return false;
        }
        Queue<Integer> queue = new LinkedList<>(noDe);
        while (!queue.isEmpty() && count <numCourses){
            int size = queue.size();
            while (size>0 && count <numCourses) {
                Integer poll = queue.poll();
                if(poll != null){
                    queue.addAll(map.get(poll));
                }
                size--;
                count++;
            }
        }
        return count >= numCourses;
    }
}
