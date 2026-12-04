/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/**
 *
 * @author MITS
 */
public class prog58 {

    public static void main(String[] args) {
       
       String s = "java" ;
       String h = "JAVA";
        System.out.println(s.length()); //length(total characters) of a String
        
        System.out.println(s.toUpperCase()); //capitalize the String
        
        System.out.println(h.toLowerCase()); //small latters of String
        
        System.out.println(s.equals(h)); //check s is equal h or not
        
        System.out.println(s.equalsIgnoreCase(h)); // 
        
        System.out.println(h.contains("av")); //checks  the av is in String or not
        
        String name = "python";
        System.out.println(name.indexOf('h')); // shows the first index of character or word
        
        
        
        String subject = "Programming";
        System.out.println(subject.substring(0,4)); // print subString from index 0 to 3 excludes index 4
        
        
        
        String word = "java ";
        System.out.println(word.replace("java","python"));
        
        String sentence = "   This is my book  ";// remove spaces from start amd ends
        System.out.println(sentence.trim());
        
        String o = "Programming";
        System.out.println(o.startsWith("Pro")); //check start characters
        
        String t = "Programming";
        System.out.println(t.endsWith("ing")); //check end characters
        
        String u = "School";
        System.out.println(u.charAt(4));
        
        
        
        String s2 = " Bachelor's of computer science";
        
        String s1 = s.concat(" Bachelor's of computer science");
        
        String s3 = s.concat(s2);
        
        System.out.println(s);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        
        
       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
       
       
    }
}
    

