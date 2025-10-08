# Variables
SRC_DIR = src
BUILD_DIR = build
MAIN_CLASS = Main

JAVA_FILES = $(wildcard $(SRC_DIR)/*.java)
CLASS_FILES = $(patsubst $(SRC_DIR)/%.java, $(BUILD_DIR)/%.class, $(JAVA_FILES))

# Default target
all: compile

# Compile Java files
compile: $(CLASS_FILES)

$(BUILD_DIR)/%.class : $(SRC_DIR)/%.java
	mkdir -p $(BUILD_DIR)
	javac -d $(BUILD_DIR) $<

# Run the program
run:
	java -cp $(BUILD_DIR) $(MAIN_CLASS)

# Clean up compiled files
clean:
	rm -rf $(BUILD_DIR)/*
