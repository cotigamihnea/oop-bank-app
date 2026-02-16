package org.poo.bankInput;

import org.poo.fileio.ObjectInput;

public final class BankInput {

    private ObjectInput objectInput;

    public BankInput(final ObjectInput objectInput) {
        this.objectInput = objectInput;
    }

    public ObjectInput getObjectInput() {
        return objectInput;
    }

}
