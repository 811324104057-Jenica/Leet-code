class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }
    static void backtrack(int[] candidates, int target, int k,
                          List<Integer> c, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(c));
            return;
        }
        for (int i = k; i < candidates.length; i++) {
            if (candidates[i] > target) {
                continue;
            }
            c.add(candidates[i]);
            backtrack(candidates, target - candidates[i], i, c, res);
            c.remove(c.size() - 1);
        }
    }
}