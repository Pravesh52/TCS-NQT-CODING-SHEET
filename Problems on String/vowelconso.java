// package Problems on String;

public class vowelconso {
    public static void main(String[] args) {
        String str="Hello World";
        str=str.toLowerCase();
        int vowel=0;
        int conso=0;
        int spacecount=0;

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowel++;
            }else if(ch==' '){
                spacecount++;
            }
            else{
                conso++;
            }
        }

        System.out.println("Vowel: "+vowel);
        System.out.println("Conso: "+conso);
    }
}
