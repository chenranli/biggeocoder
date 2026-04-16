package edu.stonybrook.cs.bmidb.biggeocoding;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyFile {
    private Scanner sc;
    private String name;
    private String nameWithoutExtension;

    public MyFile(String add) throws FileNotFoundException {
        File file = new File(add);
        this.setName(file.getName());
        this.setNameWithoutExtension(this.name);
        this.sc = new Scanner(file);
    }

    public String getNextLine() {
        return this.sc.hasNextLine() ? this.sc.nextLine() : null;
    }

    public String getNextToken() {
        return this.sc.hasNext() ? this.sc.next() : null;
    }

    public boolean hasNext() {
        return this.sc.hasNext();
    }

    public boolean hasNextLine() {
        return this.sc.hasNextLine();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameWithoutExtension() {
        return this.nameWithoutExtension;
    }

    public void setNameWithoutExtension(String nameWithoutExtension) {
        String[] temp = this.name.split("\\.");
        this.nameWithoutExtension = "";

        for(int i = 0; i < temp.length - 1; ++i) {
            this.nameWithoutExtension = this.nameWithoutExtension + temp[i];
        }

    }

    public void close() {
        this.sc.close();
    }
}