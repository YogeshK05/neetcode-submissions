class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        PriorityQueue<Interval> q = new PriorityQueue<>((a, b) -> a.start - b.start);
        for (Interval intvl: intervals) q.add(intvl);
        int endedAt = -1;
        while (q.size() > 0) {
            Interval item = q.remove();
            if (endedAt != -1 && item.start < endedAt) return false;
            endedAt = item.end;
        }
        return true;
    }
}
