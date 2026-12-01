class Solution {
    public int[] solution(String s) {
        int[] answer = new int[2];
        int zeroCount=0;
        int count = 0;
        while (!s.equals("1")) {        
            String binary = "";
            String str="";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch!='0'){
                str+=ch;
            }else{
                zeroCount++;
            }
        }
        int c = str.length();
        while (c > 0) {
            binary = (c % 2) + binary; 
            c /= 2;
        }
            s = binary;
            count++;
        }
        answer[0] = count;
        answer[1] = zeroCount;
        return answer;
    }
}