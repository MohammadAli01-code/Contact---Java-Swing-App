// 2

/*
    Relative is a simple data class (model) representing a relationship between two contacts.

    It is used in AddContact to:
        1.	Keep track of relative contacts for a contact being added or edited.
        2.	Store the type of relationship (e.g., "Brother", "Mother", "Friend").

    Key features:
        •	contact → reference to the related Contact object.
        •	relation → a String describing the relationship.

*/



public class Relative {
    private Contact contact;
    private String relation;

    public Relative(Contact contact, String relation) {
        this.contact = contact;
        this.relation = relation;
    }

    public Contact getContact() {
        return contact;
    }

    public String getRelation() {
        return relation;
    }

}
