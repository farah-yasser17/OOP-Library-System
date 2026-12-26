public abstract class LibraryItem {
    private String id;
    private String title;
    private boolean borrowed;

    private static int totalItemsCreated = 0;
    private static int nextNumber = 1;
    public LibraryItem(String title) {

    if (title == null || title.isEmpty()) {
        throw new IllegalArgumentException("Title cannot be empty");
    }

    this.title = title;

    this.id = "ITEM-" + nextNumber;
    nextNumber++;

    totalItemsCreated++;
}
public String getId() {
    return id;
}

public String getTitle() {
    return title;
}

public boolean isBorrowed() {
    return borrowed;
}
public void setId(String id) {
    if (id == null || id.isEmpty()) {
        throw new IllegalArgumentException("ID cannot be empty");
    }

    this.id = id;
}

public void setTitle(String title) {
    if (title == null || title.isEmpty()) {
        throw new IllegalArgumentException("Title cannot be empty");
    }

    this.title = title;
}
public void markBorrowed() {
    borrowed = true;
}

public void markReturned() {
    borrowed = false;
}
public abstract int getLoanPeriodDays();

public abstract String getType();
public void displayInfo() {

    String status;

    if (isBorrowed()) {
        
        status = "OUT";
    } else {
        status = "available";
    }

    System.out.println(
        getId() + " | " +
        getTitle() + " | " +
        getType() + " | loan: " +
        getLoanPeriodDays() + " days | " +
        status
    );
}
public static int getTotalItemsCreated() {
    return totalItemsCreated;
}
}
