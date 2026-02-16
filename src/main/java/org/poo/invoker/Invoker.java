package org.poo.invoker;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.bankInput.BankInput;
import org.poo.commands.Commands;

import java.util.ArrayList;
import java.util.List;

public final class Invoker {
    private final List<Commands> commandQueue = new ArrayList<>();

    /**
     * Adds a command to the command queue.
     *
     * @param command the command to be added
     */
    public void addCommand(final Commands command) {
        commandQueue.add(command);
    }

    /**
     * Executes all commands in the command queue.
     *
     * @param bankInput the bank input
     * @param output the output
     */
    public void executeCommands(final BankInput bankInput, final ArrayNode output) {
        for (Commands command : commandQueue) {
            command.execute(bankInput, output);
        }
    }
}
