class Solution {
    public int romanToInt(String s) {
        int sum = 0;
        int i = 0;
        while(i < s.length()){
            char ch = s.charAt(i);
            if(ch == 'I' && (i+1<s.length()) && s.charAt(i+1)=='V'){
                sum += 4;
                i+=2;
            }else if(ch == 'I' && (i+1<s.length()) && s.charAt(i+1)=='X'){
                sum += 9;
                i+=2;
            }else if(ch == 'X' && (i+1<s.length()) && s.charAt(i+1)=='L'){
                sum += 40;
                i+=2;
            }else if(ch == 'X' && (i+1<s.length()) && s.charAt(i+1)=='C'){
                sum += 90;
                i+=2;
            }else if(ch == 'C' && (i+1<s.length()) && s.charAt(i+1)=='D'){
                sum += 400;
                i+=2;
            }else if(ch == 'C' && (i+1<s.length()) && s.charAt(i+1)=='M'){
                sum += 900;
                i+=2;
            }else if( ch == 'I'){
                sum += 1;
                i++;
            }else if( ch == 'V'){
                sum +=5;
                i++;
            }else if( ch == 'X'){
                sum +=10;
                i++;
            }else if( ch == 'L'){
                sum +=50;
                i++;
            }else if( ch == 'C'){
                sum +=100;
                i++;
            }else if( ch == 'D'){
                sum +=500;
                i++;
            }else if( ch == 'M'){
                sum +=1000;
                i++;
            }
        }
        return sum;
    }
}
