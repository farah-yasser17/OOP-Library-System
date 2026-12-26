import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {

    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;


    public Library() {
    catalog = new HashMap<>();
    members = new HashMap<>();
    borrowedIds = new HashSet<>();
}
public void addItem(LibraryItem item) {
    catalog.put(item.getId(), item);
}
public void addMember(Member member) {
    members.put(member.getMemberId(), member);
}
public void borrowItem(String memberId, String itemId)
        throws LibraryException {
            Member member = members.get(memberId);

if (member == null) {
    throw new LibraryException("Member not found");
}

 LibraryItem item = catalog.get(itemId);

    if (item == null) {
        throw new LibraryException("Item not found");
    }

    if (item.isBorrowed()) {
        throw new LibraryException("Item is already borrowed");
    }
   
    if (!member.canBorrowMore()) {
    throw new LibraryException("Member reached borrowing limit");
}

item.markBorrowed();

member.addBorrowedItem(item);

borrowedIds.add(itemId);


}
public void returnItem(String memberId, String itemId)
        throws LibraryException {

    Member member = members.get(memberId);

    if (member == null) {
        throw new LibraryException("Member not found");
    }

  LibraryItem item = catalog.get(itemId);

    if (item == null) {
        throw new LibraryException("Item not found");
    }
if (!member.getBorrowedItems().contains(item)) {
    throw new LibraryException("Member has not borrowed this item");
}

item.markReturned();

member.removeBorrowedItem(item);

borrowedIds.remove(itemId);


}

public void listCatalog() {
     for (LibraryItem item : catalog.values()) {
    item.displayInfo();
}

}

public void printReport() {

    System.out.println("\n===== Library Report =====");

    System.out.println("Total Items: " + catalog.size());

    System.out.println("Currently Borrowed: " + borrowedIds.size());

    System.out.println("\nBorrowed Item IDs:");

    if (borrowedIds.isEmpty()) {
        System.out.println("No items are currently borrowed.");
    } else {
        for (String id : borrowedIds) {
            System.out.println(id);
        }
    }

    int books = 0;
    int magazines = 0;
    int dvds = 0;

    for (LibraryItem item : catalog.values()) {

        if (item.getType().equals("Book")) {
            books++;
        }
        else if (item.getType().equals("Magazine")) {
            magazines++;
        }
        else if (item.getType().equals("DVD")) {
            dvds++;
        }
    }

    System.out.println("\n===== Items by Type =====");

    System.out.println("Books: " + books);
    System.out.println("Magazines: " + magazines);
    System.out.println("DVDs: " + dvds);

    System.out.println("Total Items Created: "
            + LibraryItem.getTotalItemsCreated());
}
}