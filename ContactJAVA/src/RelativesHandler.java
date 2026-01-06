// 5

/*
    RelativesHandler is an interface that defines a contract for handling the addition of relatives to a contact.
    Key points:
        1.	Classes implementing this interface must provide the method:
            o	addRelative(Contact c, String relation) → adds a relative c with a given relation.
        2.	Mainly used by AddContact to:
            o	Allow SearchBox or other components to notify when a relative is selected.
            o	Maintain the list of relatives (relativesList) for the contact being added or edited.

*/


public interface RelativesHandler {

    public abstract void addRelative(Contact c, String relation);
    
} 