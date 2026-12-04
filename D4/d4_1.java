import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public static void main(String[] args) {
    File data = new File("data.txt");
    int counter = 0;

    try(Scanner sc = new Scanner(data)) {
        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            String nolead = remove_leading(line);

            if(nolead.isEmpty()) {
                counter++;
                continue;
            }
            
            for(int i = 1; i <= nolead.length(); i++) {
                boolean pattern = true;
                String[] substrings = splits(nolead, i);

                for(int x = 0; x < substrings[0].length(); x++) {
                    String base = null;
                    for(int y = 0; y < substrings.length; y++) {
                        if(base == null) {
                            base = substrings[0].charAt(x)+"";
                        }
                        String potential_pattern = null;
                        String alt = null;
                        
                        try {
                            potential_pattern = (substrings[y].charAt(x)+"").replace("?", "[roygbv\\?]");
                            alt = substrings[y].charAt(x)+"";
                        }
                        catch(Exception e) {

                        }

                        if(!(potential_pattern == null)) {
                            if(!(base.matches(potential_pattern) || (base.equals("?") && alt.matches("[roygbv\\?]")))) {
                                pattern = false;
                            }
                            if(base.equals("?") && potential_pattern.matches("[roygbv]")) {
                                base = potential_pattern;
                            }
                        }
                    }
                    
                }
                if(pattern == true) {               
                    counter+=substrings[0].length();
                    break;
                }
            }
        }
    }
    catch(FileNotFoundException e) {
        System.out.println("File not found");
    }

    System.out.println(counter);
}


public static String[] splits(String s, int i) {
    return s.split("(?<=\\G.{"+i+"})");
}

public static String remove_leading(String s) {
    String copy = s;
    while(!copy.isEmpty() && copy.charAt(0) == '?') {
        copy = copy.substring(1);
    }
    return copy;
}