#!/bin/bash

# Camera Troubleshooting Script for Keyboard-Related Camera Issues
# This script helps resolve camera blocking/access issues

echo "=== Camera Troubleshooting Tool ==="
echo "Checking camera status and potential keyboard-related blocks..."
echo

# Check if camera devices exist
echo "1. Checking available camera devices:"
ls /dev/video* 2>/dev/null || echo "No camera devices found in /dev/"
echo

# Check camera usage by processes
echo "2. Checking processes using camera:"
lsof /dev/video* 2>/dev/null || echo "No processes currently using camera devices"
echo

# Check for common camera-blocking applications
echo "3. Checking for applications that might be using the camera:"
ps aux | grep -E "(chrome|firefox|skype|zoom|teams|obs|vlc)" | grep -v grep
echo

# Check camera permissions
echo "4. Checking camera device permissions:"
ls -la /dev/video* 2>/dev/null
echo

# Check if camera is disabled in system
echo "5. Checking camera status in system:"
if command -v v4l2-ctl &> /dev/null; then
    v4l2-ctl --list-devices 2>/dev/null || echo "v4l2-utils not installed or no cameras detected"
else
    echo "v4l2-utils not installed. Install with: sudo apt install v4l-utils"
fi
echo

# Check for hardware switches (common keyboard combinations)
echo "6. Common keyboard shortcuts to enable camera:"
echo "   - Fn + F6 (Dell, HP)"
echo "   - Fn + F8 (Lenovo)"
echo "   - Fn + F10 (ASUS)"
echo "   - Fn + F2 (Acer)"
echo "   - Check for dedicated camera key on your keyboard"
echo

# Check system logs for camera-related messages
echo "7. Recent camera-related system messages:"
dmesg | grep -i "camera\|video\|uvc" | tail -5
echo

echo "=== Troubleshooting Steps ==="
echo "1. Try the keyboard shortcuts listed above"
echo "2. Check Windows Settings > Privacy & Security > Camera"
echo "3. Restart camera services (see restart_camera_services.sh)"
echo "4. Check BIOS/UEFI settings for camera disable options"
echo "5. Update camera drivers"
echo

echo "Script completed. If issues persist, run restart_camera_services.sh"