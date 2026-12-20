class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int n = mat.length;
        ArrayList<Integer> list = new ArrayList<>();
        for(int[] row : mat) {
            for(int num : row) {
                list.add(num);
            }
        }
        Collections.sort(list);
        return list.get(k-1);
    }
}