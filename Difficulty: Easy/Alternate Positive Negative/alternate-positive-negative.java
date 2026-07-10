class Solution {
    void rearrange(ArrayList<Integer> arr) {
        // code here
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        
        for(int i : arr){
            if(i >= 0) pos.add(i);
            else neg.add(i);
        }
        arr.clear();
        int common = Math.min(pos.size(), neg.size());

        for (int i = 0; i < common; i++) {
            arr.add(pos.get(i));
            arr.add(neg.get(i));
        }

        for (int i = common; i < pos.size(); i++)
            arr.add(pos.get(i));

        for (int i = common; i < neg.size(); i++)
            arr.add(neg.get(i));
    }
}