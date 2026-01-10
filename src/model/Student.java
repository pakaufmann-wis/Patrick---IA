package model;

public class Student {
    private int id; // primary key from DB
    private String name;
    private int age;
    private String parentContact;
    private int placementScore;
    private String priorExperience;
    private String suggestedLevel;
    private String assignedClass;
    private String progressNote;

    // Constructor without id
    public Student(String name, int age, String parentContact,
                   int placementScore, String priorExperience,
                   String suggestedLevel, String assignedClass,
                   String progressNote) {
        this.name = name;
        this.age = age;
        this.parentContact = parentContact;
        this.placementScore = placementScore;
        this.priorExperience = priorExperience;
        this.suggestedLevel = suggestedLevel;
        this.assignedClass = assignedClass;
        this.progressNote = progressNote;
    }

    // Constructor with id
    public Student(int id, String name, int age, String parentContact,
                   int placementScore, String priorExperience,
                   String suggestedLevel, String assignedClass,
                   String progressNote) {
        this(name, age, parentContact, placementScore,
                priorExperience, suggestedLevel, assignedClass, progressNote);
        this.id = id;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getParentContact() {
        return parentContact;
    }
    public void setParentContact(String parentContact) {
        this.parentContact = parentContact;
    }

    public int getPlacementScore() {
        return placementScore;
    }
    public void setPlacementScore(int placementScore) {
        this.placementScore = placementScore;
    }

    public String getPriorExperience() {
        return priorExperience;
    }
    public void setPriorExperience(String priorExperience) {
        this.priorExperience = priorExperience;
    }

    public String getSuggestedLevel() {
        return suggestedLevel;
    }
    public void setSuggestedLevel(String suggestedLevel) {
        this.suggestedLevel = suggestedLevel;
    }

    public String getAssignedClass() {
        return assignedClass;
    }
    public void setAssignedClass(String assignedClass) {
        this.assignedClass = assignedClass;
    }

    public String getProgressNote() {
        return progressNote;
    }
    public void setProgressNote(String progressNote) {
        this.progressNote = progressNote;
    }
}