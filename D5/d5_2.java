import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
public static void main (String[] args) {
    HashSet<Integer> reached_numbers = new HashSet<>();

    try {
        String text = Files.readString(Path.of("data.txt"));
        String [] options = text.split("\\s");
        for(String option : options) {
            reached_numbers = recurse_press(interpret(option, 0), 0, options, reached_numbers);
        }

    }
    catch(Exception e) {
        System.out.println(e);
    }

    int total = 0;
    for (int number : reached_numbers) {
        total += number;
    }

    System.out.println(total);
}

public static HashSet<Integer> recurse_press(int number, int previous, String[] options, HashSet<Integer> seen) {
    if(String.valueOf(number).length() > 4 || seen.contains(number)) {
        return seen;
    }
    seen.add(number);
    for(String option : options) {
        seen = recurse_press(interpret(option, number), number, options, seen);
    }
    return seen;
}

public static int interpret(String instruction, int number) {
    if(instruction.equals("[bksp]")) {number = (int)Math.floor(number/10);}
    else if(instruction.equals("[oct]")) {number = Integer.parseInt(Integer.toOctalString(number)); }

    else if(instruction.matches("\\[[0-9]\\]")) {
        if(number == 0) {
            number = Integer.parseInt(instruction.charAt(1)+"");
        }
        else {
            number *= 10;
            number += Integer.parseInt(instruction.charAt(1)+"");
        }
    }

    else if(instruction.matches("\\[\\*[0-9]\\]")) {number *= Integer.parseInt(instruction.charAt(2)+"");}
    else if(instruction.matches("\\[/[0-9]\\]")) {number /= (int)Math.floor(Integer.parseInt(instruction.charAt(2)+""));}
    
    else if(instruction.matches("\\[[0-9]->[0-9]\\]")) {
        String s = number+"";
        s = s.replace(instruction.charAt(1), instruction.charAt(4));
        number = Integer.parseInt(s);
    }
    return number;
}