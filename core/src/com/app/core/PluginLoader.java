package com.app.core;

import java.net.*;

public class PluginLoader extends URLClassLoader {
    public PluginLoader(URI uri) throws Exception {
        super(new URL[]{uri.toURL()});
    }
}
