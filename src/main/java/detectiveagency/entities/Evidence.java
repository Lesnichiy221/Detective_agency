package detectiveagency.entities;

public class Evidence {
    private String description;
    private String type;
    private String location;
    private String foundDate;
    private int importance;
    private String status;

    public Evidence(String description, String type, String location, String foundDate, int importance, String status){
        this.description = description;
        this.foundDate = foundDate;
        this.importance = importance;
        this.type = type;
        this.location = location;
        this.status = status;
    }

    public Evidence(String description, String type, int importance) {
        this.description = description;
        this.type = type;
        this.importance = importance;
        this.location = "не указано";       // значения по умолчанию
        this.foundDate = "сегодня";
        this.status = "найдена";
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getFoundDate() {
        return foundDate;
    }

    public void setFoundDate(String foundDate) {
        this.foundDate = foundDate;
    }

    public int getImportance() {
        return importance;
    }

    public void setImportance(int importance) {
        this.importance = importance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
