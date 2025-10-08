package com.stringutils;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class StringUtils {

    private String str;

    public StringUtils (String str) {
        this.str = str;
    }

    public int lenght(){
        try {
            return str.length();
        } catch (NullPointerException e) {
            System.out.println("String is null!");
            return 0;
        }
    }

    public char charAt(int index) {
        try {
            return str.charAt(index);
        } catch (StringIndexOutOfBoundsException e) {
            if (index < 0) {
                System.out.println("Start index cannot be less than zero!");
            }
            if (index >= str.length()) {
                System.out.println("End index cannot be greater than string length!");
            }
            return 0;
        } catch (NullPointerException e) {
            System.out.println("String is nulL!");
            return 0;
        }
    }


    public String substring(int startIndex, int endIndex) {
        try {
            return str.substring(startIndex, endIndex);
        } catch (NullPointerException e) {
            return ("String is null");
        } catch (StringIndexOutOfBoundsException e) {
            if (startIndex < 0) {
                return ("Start index cannot be less than zero!");
            }
            if (endIndex >= str.length()) {
                return ("End index cannot be greater than string length!");
            }
            if(startIndex > endIndex) {
                return ("Start index must be greater than end index!");
            }
            return "Invalid string indices!";
        }
    }

    public String toLowerCase() {
        try {
            char[] chars = str.toCharArray();
            boolean changed = false;
            for (int i = 0; i < str.length(); i++) {
                char originalChar = chars[i];
                char lowerChar = Character.toLowerCase(originalChar);
                chars[i] = lowerChar;

                if (originalChar != lowerChar) {
                    chars[i] = lowerChar;
                    changed = true;
                }
            }

            return changed ? new String(chars) : str;
        } catch (NullPointerException e) {
            return "String is null!";
        }
    }

    public String toUpperCase() {
        try {
            char[] chars = str.toCharArray();
            boolean changed = false;
            for (int i = 0; i < str.length(); i++) {
                char originalChar = chars[i];
                char upperChar = Character.toUpperCase(originalChar);
                chars[i] = upperChar;

                if (originalChar != upperChar) {
                    chars[i] = upperChar;
                    changed = true;
                }
            }

            return changed ? new String(chars) : str;
        } catch (NullPointerException e) {
            return "String is null!";
        }
    }


    public String[] split(String delimiter) {
        try {
            if (delimiter.isEmpty()) {
                return new String[]{str};
            }

            List<String> result = new ArrayList<>();
            int start = 0;
            int end;

            while ((end = str.indexOf(delimiter, start)) != -1) {
                result.add(str.substring(start, end));
                start = end + delimiter.length();
            }

            result.add(str.substring(start));

            return result.toArray(new String[0]);
        } catch (NullPointerException e) {
            if (delimiter == null) {
                System.out.println ("Delimiter cannot be null!");
            }
            if (str == null) {
                System.out.println("String is null!");
            }
            return null;
        }
    }

    public String[] splitRegex(String regex) {
        try {
            return str.split(regex);
        } catch (java.util.regex.PatternSyntaxException e) {
            System.out.println("Incorrect regex: " + e.getMessage());
            return null;
        } catch (NullPointerException e) {
            if (regex == null) {
                System.out.println ("Regex cannot be null!");
            }
            if (str == null) {
                System.out.println ("String is null!");
            }
            return null;
        }
    }

    public String join(String str1) {
        if (str == null) {
            return "First string is null!";
        }
        if (str1 == null) {
            return "Second string is null!";
        }
        StringBuilder result = new StringBuilder();
        result.append(str);
        result.append(str1);

        return result.toString();

    }

    public String replace(String target, String replacement) {
        if (target == null) {
            return ("Target cannot be null!");
        }
        if (replacement == null) {
            return ("Replacement cannot be null!");
        }
        if (str == null) {
            return ("String is null!");
        }
        if (target.isEmpty()) {
            return str;
        }

        StringBuilder result = new StringBuilder();
        int start = 0;
        int end;

        while ((end = str.indexOf(target, start)) != -1) {
            result.append(str.substring(start, end));
            result.append(replacement);
            start = end + target.length();
        }

        result.append(str.substring(start));
        return result.toString();
    }

    public boolean equalsIgnoreCase(String str1) {
        try {
            if (str == str1) {
                return true;
            }

            return str.toLowerCase().equals(str1.toLowerCase());
        } catch (NullPointerException e) {
            if (str == null) {
                System.out.println("First string is null!");
                return false;
            }
            if (str1 == null) {
                System.out.println("Second string is null!");
                return false;
            }
            return false;
        }
    }

    public int indexOf(String substring) {
        try {
            if (str.indexOf(substring, 0) == -1) {
                System.out.println("Substring is not in the string!");
                return 0;
            } else {
                return str.indexOf(substring, 0);
            }
        } catch (NullPointerException e) {
            if (str == null) {
                System.out.println("First string is null!");
            }
            System.out.println("Substring is null!");
            return 0;
        }

    }

    public int indexOf(String substring, int fromIndex) {
        try {
            if (fromIndex < 0) {
                fromIndex = 0;
            }
            return str.indexOf(substring, fromIndex);
        } catch (NullPointerException e) {
            if (str == null) {
                System.out.println("String is null!");
            }
            if (substring == null) {
                System.out.println("Substring is null!");
            }
            return 0;
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Incorrect start index: " + fromIndex + ". String length: " + (str != null ? str.length() : 0));
            return 0;
        }

    }

    public String format(Object... args) {
        try {
            if (args == null || args.length == 0) {
                return str;
            }

            String result = str;
            for (int i = 0; i < args.length; i++) {
                String placeholder = "{" + i + "}";
                String value = args[i] != null ? args[i].toString() : "null";
                result = result.replace(placeholder, value);
            }

            return result;
        } catch (NullPointerException e) {
            return "String is null!";
        }
    }

    public boolean isEmpty() {
        try {
            return str.isEmpty();
        } catch (NullPointerException e) {
            System.out.println("String is null!");
            return str == null;
        }
    }

    public String trim() {
        try {
            int start = 0;
            int end = str.length() - 1;

            while (start <= end && Character.isWhitespace(str.charAt(start))) {
                start++;
            }

            while (end >= start && Character.isWhitespace(str.charAt(end))) {
                end--;
            }

            return str.substring(start, end + 1);
        } catch (NullPointerException e) {
            System.out.println("String is null!");
            return null;
        }
    }

    public int countMatches(String substring) {
        try {
            if (str.isEmpty() || substring.isEmpty()) {
                return 0;
            }

            int count = 0;
            int index = 0;

            while ((index = str.indexOf(substring, index)) != -1) {
                count++;
                index += substring.length();
            }

            return count;
        } catch (NullPointerException e) {
            if (str == null) {
                System.out.println("String is null!");
            }
            if (substring == null) {
                System.out.println("Substring is null!");
            }
            return 0;
        }
    }

    public String repeat(int count) {
        try {
            if (count == 0) {
                return str;
            }
            if (count == -1) {
                System.out.println("Amount of repeat cannot be null");
                return null;
            }
            if (str == null) {
                System.out.println("String is null");
                return null;
            }

            StringBuilder result = new StringBuilder();
            for (int i = 0; i < count; i++) {
                result.append(str);
            }
            return result.toString();
        } catch (OutOfMemoryError e) {
            System.out.println("Not enough memory to repeat the string " + count + " times");
            return null;
        }
    }
}

