#!/bin/bash

# Check if Appium is already installed
if ! command -v appium &> /dev/null; then
  echo "Appium not found. Installing..."
  npm install -g appium
else
  echo "Appium is already installed."
fi

# Print Appium version
appium -v

# Check if UIAutomator2 is already installed
if ! appium driver list --installed | grep -q "uiautomator2"; then
  echo "Installing UIAutomator2 driver..."
  appium driver install uiautomator2
else
  echo "UIAutomator2 driver already installed."
fi

# Kill any running Appium instances
pkill -f "appium" 2>/dev/null

# Start Appium in background with logging
echo "Starting Appium server in background..."
nohup appium --log-level warn --log-timestamp --local-timezone > appium.log 2>&1 &

# Wait for Appium to start
sleep 10

# Check if Appium server is running
echo "Checking Appium server status..."
curl http://127.0.0.1:4723/wd/hub/sessions || echo "Appium check failed"
