
class Solution {
    public String capitalizeTitle(String title) {
        String[] arr = title.split(" ");
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];
            if (s.length() < 3) ans.append(s.toLowerCase());
            else {
                for (int j = 0; j < s.length(); j++) {
                    if (j == 0) ans.append(Character.toUpperCase(s.charAt(j)));
                    else ans.append(Character.toLowerCase(s.charAt(j)));
                }
            }if (i < arr.length - 1) ans.append(" ");
        }return ans.toString();
    }
}
