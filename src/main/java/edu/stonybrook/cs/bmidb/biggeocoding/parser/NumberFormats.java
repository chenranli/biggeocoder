//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package edu.stonybrook.cs.bmidb.biggeocoding.parser;

import java.util.Arrays;
import java.util.List;

public class NumberFormats {
    boolean isValidInput = true;
    long result = 0L;
    long finalResult = 0L;
    List<String> allowedStrings = Arrays.asList("zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety", "hundred", "thousand", "million", "billion", "trillion");

    public NumberFormats() {
    }

    public long convertWordToLong(String input) {
        if (input != null && input.length() > 0) {
            input = input.replaceAll("-", " ");
            input = input.toLowerCase().replaceAll(" and", " ");
            String[] splittedParts = input.trim().split("\\s+");

            for(String str : splittedParts) {
                if (!this.allowedStrings.contains(str)) {
                    this.isValidInput = false;
                    System.out.println("Invalid word found : " + str);
                    break;
                }
            }

            if (this.isValidInput) {
                for(String str : splittedParts) {
                    if (str.equalsIgnoreCase("zero")) {
                        this.result += 0L;
                    } else if (str.equalsIgnoreCase("one")) {
                        ++this.result;
                    } else if (str.equalsIgnoreCase("two")) {
                        this.result += 2L;
                    } else if (str.equalsIgnoreCase("three")) {
                        this.result += 3L;
                    } else if (str.equalsIgnoreCase("four")) {
                        this.result += 4L;
                    } else if (str.equalsIgnoreCase("five")) {
                        this.result += 5L;
                    } else if (str.equalsIgnoreCase("six")) {
                        this.result += 6L;
                    } else if (str.equalsIgnoreCase("seven")) {
                        this.result += 7L;
                    } else if (str.equalsIgnoreCase("eight")) {
                        this.result += 8L;
                    } else if (str.equalsIgnoreCase("nine")) {
                        this.result += 9L;
                    } else if (str.equalsIgnoreCase("ten")) {
                        this.result += 10L;
                    } else if (str.equalsIgnoreCase("eleven")) {
                        this.result += 11L;
                    } else if (str.equalsIgnoreCase("twelve")) {
                        this.result += 12L;
                    } else if (str.equalsIgnoreCase("thirteen")) {
                        this.result += 13L;
                    } else if (str.equalsIgnoreCase("fourteen")) {
                        this.result += 14L;
                    } else if (str.equalsIgnoreCase("fifteen")) {
                        this.result += 15L;
                    } else if (str.equalsIgnoreCase("sixteen")) {
                        this.result += 16L;
                    } else if (str.equalsIgnoreCase("seventeen")) {
                        this.result += 17L;
                    } else if (str.equalsIgnoreCase("eighteen")) {
                        this.result += 18L;
                    } else if (str.equalsIgnoreCase("nineteen")) {
                        this.result += 19L;
                    } else if (str.equalsIgnoreCase("twenty")) {
                        this.result += 20L;
                    } else if (str.equalsIgnoreCase("thirty")) {
                        this.result += 30L;
                    } else if (str.equalsIgnoreCase("forty")) {
                        this.result += 40L;
                    } else if (str.equalsIgnoreCase("fifty")) {
                        this.result += 50L;
                    } else if (str.equalsIgnoreCase("sixty")) {
                        this.result += 60L;
                    } else if (str.equalsIgnoreCase("seventy")) {
                        this.result += 70L;
                    } else if (str.equalsIgnoreCase("eighty")) {
                        this.result += 80L;
                    } else if (str.equalsIgnoreCase("ninety")) {
                        this.result += 90L;
                    } else if (str.equalsIgnoreCase("hundred")) {
                        this.result *= 100L;
                    } else if (str.equalsIgnoreCase("thousand")) {
                        this.result *= 1000L;
                        this.finalResult += this.result;
                        this.result = 0L;
                    } else if (str.equalsIgnoreCase("million")) {
                        this.result *= 1000000L;
                        this.finalResult += this.result;
                        this.result = 0L;
                    } else if (str.equalsIgnoreCase("billion")) {
                        this.result *= 1000000000L;
                        this.finalResult += this.result;
                        this.result = 0L;
                    } else if (str.equalsIgnoreCase("trillion")) {
                        this.result *= 1000000000000L;
                        this.finalResult += this.result;
                        this.result = 0L;
                    }
                }

                this.finalResult += this.result;
                this.result = 0L;
            }
        }

        return this.finalResult;
    }

    public String convertIntToOrdinal(int i) {
        String[] sufixes = new String[]{"th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th"};
        switch (i % 100) {
            case 11:
            case 12:
            case 13:
                return i + "th";
            default:
                return i + sufixes[i % 10];
        }
    }
}
