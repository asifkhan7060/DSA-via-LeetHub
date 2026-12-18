class Solution {
    public String categorizeBox(int length, int width, int height, int mass) {

        // Sucess with some mistakes (see note at bottom)

        long volume = (long) length * width * height;
        double tenRaisetoFour = Math.pow(10,4);
        double tenRaisetoNine = Math.pow(10,9);

        String check = "";

        if(length>=10000 || width>=10000 || height>=tenRaisetoFour || volume>=tenRaisetoNine){
            check = check + "1"; // Bulky
        }else{
            check = check + "0";
        }

        if(mass>=100){
            check = check + "1"; // Heavy
        }else{
            check = check + "0"; 
        }

        if(check.equals("00")){
            return "Neither";
        }else if(check.equals("11")){
            return "Both";
        }else if(check.equals("10")){
            return "Bulky";
        }else if(check.equals("01")){
            return "Heavy"; 
        }else{
            return null;
        }

        // NOTE -

        /**
        1) Math.pow() always returns Double

        2) 
        - == with primitives: Compares actual values.
        - == with objects: Compares references (object identity).
        - .equals() with Strings: Compares actual content.

        Therefore, whenever you want to compare the content of two Strings, use .equals() instead of ==.

        3) Typecasting -

            Since above arguments is int values so volume cant be direct double
            we need to typecast on rightside
            ex- long volume = (long) length * width * height;
        */
    }
}