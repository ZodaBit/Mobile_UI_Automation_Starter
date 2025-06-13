echo "Installing APK on emulator 5554..."
adb -s emulator-5554 install -t -g ./app/cbe.apk

echo "Installing APK on emulator 5556..."
adb -s emulator-5556 install -t -g ./app/cbe.apk

# Verifying that the app is installed on emulator 5554
echo "Checking installed packages on emulator 5554:"
adb -s emulator-5554 shell pm list packages | grep cbe || echo "Package not found on emulator 5554"

# Verifying that the app is installed on emulator 5556
echo "Checking installed packages on emulator 5556:"
adb -s emulator-5556 shell pm list packages | grep cbe || echo "Package not found on emulator 5556"
