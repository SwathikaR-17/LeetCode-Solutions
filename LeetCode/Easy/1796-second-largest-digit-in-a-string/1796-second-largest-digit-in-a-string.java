class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++) {
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) {
                int num = Character.getNumericValue(ch);
                if(!list.contains(num))
                    list.add(num);
            } else 
                continue;
        }
        list.sort(null);
        // System.out.print(list);
        return list.size()>1?list.get(list.size()-2):-1;
    }
}