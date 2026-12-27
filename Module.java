package com.hexobro.midnight;

public final class Module {
    public final String category;
    public final String name;
    public boolean enabled;

    public Module(String category, String name) {
        this.category = category;
        this.name = name;
    }
}
