import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
public static void main (String[] args) {
    HashSet<Integer> reached_numbers = new HashSet<>();

    try {
        String text = Files.readString(Path.of("data.txt"));
        String [] options = text.split("\\s");
        ArrayList<String[]> combos = combinations(options);
        for(String[] combo : combos) {
            int number = 0;
            for(String instruction : combo) {
                number = interpret(instruction, number);
            }
            reached_numbers.add(number);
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

public static ArrayList<String[]> combinations(String[] input) {
    ArrayList<String[]> output = new ArrayList<>();
    for(int x = 0; x < input.length; x++) {
        String[] combinations_x = {input[x]};
        output.add(combinations_x);
        for(int y = 0; y < input.length; y++) {
            String[] combinations_xy = {input[x], input[y]};
            output.add(combinations_xy);
            for(int z = 0; z < input.length; z++) {
                String[] combinations_xyz = {input[x], input[y], input[z]};
                output.add(combinations_xyz);
            }
        }
    }
    return output;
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