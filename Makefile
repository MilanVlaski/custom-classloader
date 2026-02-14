CORE_OUT = bin/core
PLUGIN_OUT = bin/plugins/module1

CORE_SRC = core/src
PLUGIN_SRC = plugins/src

all: clean compile run
compile: core-compile plugin-compile


core-compile:
	@echo "Compiling Core..."
	javac -d $(CORE_OUT) $(shell find $(CORE_SRC) -name "*.java")


run:
	@echo "Starting Server..."
	java -cp $(CORE_OUT) com.app.core.Server


plugin-compile:
	@echo "Compiling Plugins..."
	javac -d $(PLUGIN_OUT) -cp $(CORE_OUT) $(shell find $(PLUGIN_SRC) -name "*.java")


clean:
	rm -rf bin/
