
public class Job {

    private String id;
    private String studentName;
    private String documentName;
    private int pages;

    public Job() {
        id = "";
        studentName = "";
        documentName = "";
        pages = 0;
    }

    public Job(String id, String studentName,
               String documentName, int pages) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Job ID cannot be empty");
        }

        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }

        if (documentName == null || documentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Document name cannot be empty");
        }

        if (pages <= 0) {
            throw new IllegalArgumentException("Pages must be positive");
        }

        this.id = id;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public void displayJob() {

        System.out.println("Job ID: " + id);
        System.out.println("Student Name: " + studentName);
        System.out.println("Document Name: " + documentName);
        System.out.println("Pages: " + pages);
    }

    @Override
    public String toString() {
        return id + " | " + studentName
                + " | " + documentName
                + " | " + pages + " pages";
    }
}
