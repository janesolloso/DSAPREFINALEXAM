/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sollosostacklinked;

/**
 *
 * @author User
 */
public class Student {
    String Id;
    String name;
    String program;

    public Student(String Id, String name, String program) {
        this.Id = Id;
        this.name = name;
        this.program = program;
    }

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    @Override
    public String toString() {
        return "Id: " + Id + "\n"
                + "Name: " + name +"\n"
                +"Program: " + program;
    }
    
    
}
