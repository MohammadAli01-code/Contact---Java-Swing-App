// 4

/*
    RemoverListener is an interface that defines a contract for removing dynamic form fields.
    Key points:
        1.	Classes implementing this interface must provide:
            o	removeField(int id) → removes a form field identified by its id.
        2.	Mainly used by ExtraField to notify the parent form (AddContact) when the "X" button is clicked.

*/

public interface RemoverListener {

    void removeField(int id);
    
}
