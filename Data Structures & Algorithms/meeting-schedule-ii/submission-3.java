/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.isEmpty()) {
            return 0;
        }
        intervals.sort((a, b) -> a.start - b.start);
        for (Interval i : intervals) {
            System.out.printf("(%d,%d),", i.start, i.end);
        }
        List<AtomicInteger> dayEnds = new ArrayList<>();
        dayEnds.add(new AtomicInteger(intervals.get(0).end));
        for (int i = 0; i < intervals.size() - 1; i++) {
            Interval current = intervals.get(i);
            Interval next = intervals.get(i + 1);
            if (next.start < current.end) {
                System.out.println(dayEnds);
                dayEnds.stream()
                        .filter(end -> next.start >= end.get())
                        .findFirst()
                        .ifPresentOrElse(end -> end.set(next.end), () -> {
                            System.out.println("No day found");
                            dayEnds.add(new AtomicInteger(next.end));});
            }
        }
        return dayEnds.size();
    }
}
