package com.app.plugin;

import com.app.core.Message;

public class ModuleImpl implements Message {

    @Override
    public String message() {
        return "hello 1";
    }
}
