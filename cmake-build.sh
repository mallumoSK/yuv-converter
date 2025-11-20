#!/bin/sh
# Create build directory
mkdir -p build

# Change to build directory
cd build

# Run CMake to configure the project
cmake ..

# Compile the project
make

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful. Copying libyuvconverter.so to working directory."
    # Copy the compiled library to the parent directory (working directory)
    cp libyuvconverter.so ../
else
    echo "Compilation failed. Keeping build directory for inspection."
    exit 1
fi

# Change back to the working directory
cd ..

# Delete the build directory
rm -rf build

echo "Build process completed and build directory removed."