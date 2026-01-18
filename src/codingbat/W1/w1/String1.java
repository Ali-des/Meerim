package codingbat.W1.w1;

public class String1 {
    public boolean sleepIn(boolean weekday, boolean vacation) {
        if (weekday == false && vacation == false) {
            return true;
        } else if (weekday == true && vacation == false) {
            return false;
        } else if (weekday == false && vacation == true) {
            return true;
        } else if (weekday == true && vacation == true) {
            return true;
        }
        return sleepIn(weekday, vacation);
    }

    public boolean monkeyTrouble(boolean aSmile, boolean bSmile) {
        if (aSmile == true && bSmile == true) {
            return true;
        } else if (aSmile == false && bSmile == false) {
            return true;
        } else if (aSmile == true && bSmile == false) {
            return false;
        } else if (aSmile == false && bSmile == true) {
            return false;
        }
        return monkeyTrouble(aSmile, bSmile);
    }

    public int sumDouble(int a, int b) {
        if (a > b) {
            return a + b;
        } else if (a < b) {
            return a + b;
        } else if (a == b) {
            return a + a + b + b;
        }
        return sumDouble(a, b);

    }

    public int diff21(int n) {
        if (n <= 21) {
            return 21 - n;
        } else if (n > 21) {
            return (n - 21) * 2;
        } else if (n == 21) {
            return n - 21;
        }
        return diff21(n);
    }
    public boolean parrotTrouble(boolean talking, int hour) {
        if (talking==true&&hour<7&&hour>20){
            return true;
        } else if (talking==false&&hour>7&&hour<20) {
            return false;
        } else if (talking==true&&hour<7) {
            return true;
        } else if (talking==true&&hour>20) {
            return true;
        }
        return false;
    }
    public boolean makes10(int a, int b) {
        if (a == 10|| b==10){
            return true;
        } else if (a+b==10) {
            return true;
        }else {
            return false;
        }
    }
    public boolean nearHundred(int n) {
        return ((Math.abs(100 - n) <= 10) ||
                (Math.abs(200 - n) <= 10));
    }
    public boolean posNeg(int a, int b, boolean negative) {
        if (negative) {
            return (a < 0 && b < 0);
        }
        else {
            return ((a < 0 && b > 0) || (a > 0 && b < 0));
        }
    }
    public String notString(String str) {
        if (str.startsWith("not")){
            return str;
        }else {
            return "not "+str;
        }

    }
    public String missingChar(String str, int n) {
        return str.substring(0,n)+str.substring(n+1);
    }

}
