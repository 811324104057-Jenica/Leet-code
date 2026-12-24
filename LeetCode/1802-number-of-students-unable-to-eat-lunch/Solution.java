class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < students.length; i++) {
            q.add(students[i]);
        }
        int i = 0,c=0;
        while (!q.isEmpty() && c < q.size()) {
            if (q.peek() == sandwiches[i]) {
                q.poll();
                i++;
                c = 0;
            }
            else {
                q.add(q.poll());
                c++;
            }
        }
      return c;
    }
}