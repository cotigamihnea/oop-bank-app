package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;

public interface Commands {
    /**
     * Executes the command with the given bank input and outputs the result.
     *
     * @param bankInput the input data for the bank operation
     * @param output the output node to store the result of the command execution
     */
    void execute(BankInput bankInput, ArrayNode output);
}
