#!/bin/bash

# Camera Service Restart Script
# Helps resolve camera access issues by restarting related services

echo "=== Camera Service Restart Tool ==="
echo "This script will attempt to restart camera-related services"
echo

# Kill processes that might be blocking the camera
echo "1. Stopping applications that might be using the camera..."

# Common applications that use camera
CAMERA_APPS=("chrome" "firefox" "skype" "zoom" "teams" "obs-studio" "vlc" "cheese" "guvcview")

for app in "${CAMERA_APPS[@]}"; do
    if pgrep "$app" > /dev/null; then
        echo "   Found $app running, attempting to close..."
        pkill "$app" 2>/dev/null
        sleep 1
    fi
done

echo "2. Reloading camera kernel modules..."
# Reload USB video class (UVC) driver
sudo modprobe -r uvcvideo 2>/dev/null
sleep 2
sudo modprobe uvcvideo 2>/dev/null

echo "3. Restarting USB subsystem (if needed)..."
# Reset USB devices (be careful with this)
# Uncomment the following lines if other methods don't work
# echo "   Resetting USB hub..."
# for usb_ctrl in /sys/bus/usb/devices/usb*; do
#     echo 0 | sudo tee $usb_ctrl/authorized 2>/dev/null
#     sleep 1
#     echo 1 | sudo tee $usb_ctrl/authorized 2>/dev/null
# done

echo "4. Checking camera status after restart..."
sleep 3

# Check if camera is now available
if ls /dev/video* &>/dev/null; then
    echo "   ✓ Camera devices found:"
    ls -la /dev/video*
else
    echo "   ✗ No camera devices detected"
fi

echo
echo "5. Testing camera access..."
if command -v v4l2-ctl &> /dev/null; then
    v4l2-ctl --list-devices 2>/dev/null || echo "   No cameras detected by v4l2-ctl"
else
    echo "   Install v4l-utils to test camera: sudo apt install v4l-utils"
fi

echo
echo "=== Additional Steps if Camera Still Not Working ==="
echo "1. Check BIOS/UEFI settings - camera may be disabled there"
echo "2. Try different USB ports (for external cameras)"
echo "3. Check Windows Device Manager for driver issues"
echo "4. Run Windows Troubleshooter: Settings > Update & Security > Troubleshoot"
echo "5. Update camera drivers from manufacturer website"
echo
echo "Script completed!"