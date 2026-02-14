Learning about Java dynamic  class loading.

## How To Run?
Prerequisites are:
- GNU make
- bash
- Java installed (probably works even on Java 8)

1. `make` to start the server
2. In another terminal, write `echo anything | nc localhost 8000`. Expecting 'hello 1'.
3. Change the message in `plugins/src/com/app/plugin/ModuleImpl.java` from, say, 'hello 1' to 'hello 2', or use `sed -i 's/hello 1/hello 2/' plugins/src/com/app/plugin/ModuleImpl.java`
4. `make plugin-compile` to recompile what you just wrote, so that it can be class loaded.
5. `echo reload | nc localhost 8000` expecting the server to reload the class.
6. `echo anything | nc localhost 8000` expecting 'hello 2'.
