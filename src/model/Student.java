package model;

public class Student {
    private int id;
    private String name;
    private int age;
    private String parentContact;
    private int placementScore;
    private String priorExperience;
    private String suggestedLevel;
    private String assignedClass;
    private String progressNote;

    // Constructor for NEW students (no id yet)
    public Student(String name, int age, String parentContact, int placementScore,
                   String priorExperience, String suggestedLevel, String assignedClass, String progressNote) {
        this(-1, name, age, parentContact, placementScore, priorExperience, suggestedLevel, assignedClass, progressNote);
    }

    // Constructor for students read from DB (has id)
    public Student(int id, String name, int age, String parentContact, int placementScore,
                   String priorExperience, String suggestedLevel, String assignedClass, String progressNote) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.parentContact = parentContact;
        this.placementScore = placementScore;
        this.priorExperience = priorExperience;
        this.suggestedLevel = suggestedLevel;
        this.assignedClass = assignedClass;
        this.progressNote = progressNote;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getParentContact() { return parentContact; }
    public int getPlacementScore() { return placementScore; }
    public String getPriorExperience() { return priorExperience; }
    public String getSuggestedLevel() { return suggestedLevel; }
    public String getAssignedClass() { return assignedClass; }
    public String getProgressNote() { return progressNote; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setParentContact(String parentContact) { this.parentContact = parentContact; }
    public void setPlacementScore(int placementScore) { this.placementScore = placementScore; }
    public void setPriorExperience(String priorExperience) { this.priorExperience = priorExperience; }
    public void setSuggestedLevel(String suggestedLevel) { this.suggestedLevel = suggestedLevel; }
    public void setAssignedClass(String assignedClass) { this.assignedClass = assignedClass; }
    public void setProgressNote(String progressNote) { this.progressNote = progressNote; }
}