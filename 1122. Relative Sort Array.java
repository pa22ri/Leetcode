class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : arr1) {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int[] ans = new int[n1];
        int index = 0;
        for(int num : arr2) {
            int i = map.get(num);
            for(int j=0;j<i;j++) {
                ans[index++] = num;
            }
            map.remove(num);
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        Collections.sort(list);
        for(int num : list) {
            int i = map.get(num);
            for(int j=0;j<i;j++) {
                ans[index++] = num;
            }
        }
        return ans;
    }
}