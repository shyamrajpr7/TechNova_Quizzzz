#!/bin/bash
# QuizMaster Pro — Build & Run Script
# Usage: chmod +x run.sh && ./run.sh

echo "🧠 QuizMaster Pro — Build Script"
echo "================================="

# 1. Create output directory
mkdir -p out

# 2. Compile all Java files
echo "📦 Compiling..."
javac -d out \
  src/util/UITheme.java \
  src/model/Question.java \
  src/model/Quiz.java \
  src/data/QuestionBank.java \
  src/ui/HomeScreen.java \
  src/ui/QuizScreen.java \
  src/ui/ResultScreen.java \
  src/Main.java

if [ $? -ne 0 ]; then
  echo "❌ Compilation failed!"
  exit 1
fi

echo "✅ Compilation successful!"

# 3. Package JAR
echo "🗜️  Packaging JAR..."
echo "Main-Class: Main" > manifest.txt
jar cfm QuizMaster.jar manifest.txt -C out .
rm manifest.txt

echo "✅ QuizMaster.jar created!"
echo ""

# 4. Run
echo "🚀 Launching QuizMaster Pro..."
java -jar QuizMaster.jar
