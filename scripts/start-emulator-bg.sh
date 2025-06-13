#!/bin/bash
set -e

echo "Creating AVD for Emulator 2..."
avdmanager create avd --force \
  -n test2 \
  --abi 'google_apis/x86_64' \
  --package 'system-images;android-28;google_apis;x86_64' \
  --device 'Nexus 5'

echo "Starting Emulator 2 on port 5556..."
nohup emulator -port 5556 -avd test2 \
  -no-window \
  -gpu swiftshader_indirect \
  -no-snapshot \
  -noaudio \
  -no-boot-anim > emulator2.log 2>&1 &

# Wait for Emulator 2 to fully boot
echo "Waiting for Emulator 2 to boot..."
for i in {1..60}; do
  if adb -s emulator-5556 shell getprop sys.boot_completed 2>/dev/null | grep -q "1"; then
    echo "Emulator 2 is ready!"
    break
  fi
  echo "Still waiting for Emulator 2 to boot... (${i}/60)"
  sleep 5
done

# Final check if boot failed
if ! adb -s emulator-5556 shell getprop sys.boot_completed | grep -q "1"; then
  echo "❌ Error: Emulator 2 failed to boot in time."
  exit 1
fi

echo "Disabling animations on Emulator 2..."
adb -s emulator-5556 shell settings put global window_animation_scale 0
adb -s emulator-5556 shell settings put global transition_animation_scale 0
adb -s emulator-5556 shell settings put global animator_duration_scale 0

# Show connected devices and emulator AVD names
adb devices
echo "Emulator 1 (5554):"
adb -s emulator-5554 emu avd name

echo "Emulator 2 (5556):"
adb -s emulator-5556 emu avd name












#
##!/bin/bash
#set -e
#
## Set your SDK root directory
#export ANDROID_SDK_ROOT=$HOME/Android/Sdk
#export PATH=$ANDROID_SDK_ROOT/emulator:$ANDROID_SDK_ROOT/tools:$ANDROID_SDK_ROOT/tools/bin:$ANDROID_SDK_ROOT/platform-tools:$PATH
#
## Emulator config
#AVD_NAME=${1:-test2}
#AVD_PORT=${2:-5556}
#ANDROID_API="28"
#ABI="google_apis/x86_64"
#SYSTEM_IMAGE="system-images;android-${ANDROID_API};google_apis;x86_64"
#DEVICE="Nexus 5"
#
## Check for sdkmanager
#if ! command -v sdkmanager &> /dev/null; then
#  echo "sdkmanager not found. Installing Command Line Tools..."
#  mkdir -p "$ANDROID_SDK_ROOT/cmdline-tools"
#  cd "$ANDROID_SDK_ROOT/cmdline-tools"
#  curl -O https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip
#  unzip commandlinetools-linux-*.zip -d latest
#  export PATH=$ANDROID_SDK_ROOT/cmdline-tools/latest/bin:$PATH
#  cd -
#fi
#
## Accept all SDK licenses
#yes | sdkmanager --licenses
#
## Install required components
#sdkmanager --install "platform-tools" \
#                    "emulator" \
#                    "platforms;android-${ANDROID_API}" \
#                    "${SYSTEM_IMAGE}" \
#                    "cmdline-tools;latest"
#
## Create AVD
#echo "Creating AVD: $AVD_NAME"
#echo "no" | avdmanager create avd --force -n "$AVD_NAME" \
#    --abi "$ABI" \
#    --package "$SYSTEM_IMAGE" \
#    --device "$DEVICE"
#
## Start Emulator
#echo "Starting Emulator $AVD_NAME on port $AVD_PORT..."
#nohup emulator -avd "$AVD_NAME" \
#    -port "$AVD_PORT" \
#    -no-window \
#    -gpu swiftshader_indirect \
#    -no-snapshot \
#    -noaudio \
#    -no-boot-anim > "$AVD_NAME.log" 2>&1 &
#
## Wait for emulator to boot
#echo "Waiting for emulator to boot..."
#for i in {1..60}; do
#  if adb -s emulator-${AVD_PORT} shell getprop sys.boot_completed 2>/dev/null | grep -q "1"; then
#    echo "✅ Emulator $AVD_NAME is ready!"
#    break
#  fi
#  echo "⏳ Waiting... ($i/60)"
#  sleep 5
#done
#
## Final check
#if ! adb -s emulator-${AVD_PORT} shell getprop sys.boot_completed | grep -q "1"; then
#  echo "❌ Error: Emulator failed to boot in time."
#  exit 1
#fi
#
## Disable animations
#adb -s emulator-${AVD_PORT} shell settings put global window_animation_scale 0
#adb -s emulator-${AVD_PORT} shell settings put global transition_animation_scale 0
#adb -s emulator-${AVD_PORT} shell settings put global animator_duration_scale 0
#
## Done
#adb devices
#adb -s emulator-${AVD_PORT} emu avd name
#
