package org.poo.alias;


import lombok.Data;

@Data
public class Alias {

    private final String alias;
    private final String iBAN;

    public Alias(final String alias, final String iBAN) {
        this.alias = alias;
        this.iBAN = iBAN;
    }
}
