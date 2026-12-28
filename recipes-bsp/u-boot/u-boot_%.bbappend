FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI:append = " \
    file://0001-phy-mxl-8611x-add-driver-for-MaxLinear-mxl-8611x-PHY.patch \
    file://0002-Merge-with-initial-patch-for-backporting.patch \
    file://0003-Fixup-for-device-tree-patch.patch \
    file://0004-lib-add-tlv_eeprom-library.patch \
    file://0005-cmd-tlv_eeprom-port-to-new-shared-tlv-library.patch \
    file://0006-lib-tlv_eeprom-add-getters-for-vendor-extension-fiel.patch \
    file://0007-net-Add-TCP-protocol.patch \
    file://0008-net-Add-wget-application.patch \
    file://0009-Hailo-15-SolidRun-initial-support.patch \
    file://0010-Read-macs-from-tlv-on-boot.patch \
    file://0011-Update-DDR-binding.patch \
    file://0012-Fix-eMMC-drive-strength-in-the-u-boot.patch \
    file://0013-SR-carrier-selection-support.patch \
    file://0014-Wifi-Support.patch \
    file://0015-SR-SOM-keep-only-valid-and-stable-menu-entries.patch \
    file://0016-SR-SOM-SPL-Schange-fallback-do-mmc2-and-uart.patch \
    file://0017-hailo15-solidrun-option-to-force-uart-boot-with-gpio.patch \
    file://0018-hailo15-solidrun-swupdate-support.patch \
    file://0019-gpio-Enable-hogging-support-in-SPL.patch \
    file://0020-hailo15-gpio-support-for-SPL.patch \
    file://0021-Set-machine-name-in-the-u-boot-env.patch \
    file://0022-Enable-SOM-rev-1.0-and-1.1-cosupport-for-a-single-u-.patch \
    file://0023-TLV-Lib-Make-default-mac-count-1.patch \
    file://0024-Remove-gpio8-from-u-boot-pinctr-conflict-with-rev-1.patch \
    file://0025-Update-DDR-binding.patch \
    file://0026-enlarge-SPL-stack.patch \
    file://0027-add-v1.11-SWUpdate-env-prerequisites.patch \
    file://0028-ddr-add-SolidRun-SOM-DDR-configuration-node.patch \
    file://0029-bootmenu-start-SWUpdate-when-the-SCU-remote-update-flag-is-set.patch \
    file://0030-hailo15-solidrun-restore-the-mmc2_boot-SPL-source-and-tidy-the-SWUpdate-env.patch \
    file://0031-hailo15-solidrun-make-the-EEPROM-based-fitImage-configuration-selection-optional.patch \
    file://0032-hailo15-solidrun-select-the-kernel-DT-from-the-carrier-EEPROM.patch \
    file://0033-hailo15-solidrun-choose-the-AIoT-DT-when-an-unprogrammed-EEPROM-answers-on-I2C1.patch \
    file://0034-hailo15-solidrun-boot-the-flashing-ramdisk-with-the-detected-carrier-configuration.patch \
    file://0035-usb-xhci-flush-the-input-control-context-before-Address-Device.patch \
    file://0036-usb-xhci-do-not-free-the-private-data-when-xhci_register-fails.patch \
    file://0037-usb-xhci-return-an-error-on-failed-transfers-instead-of-crashing-based-on-v2024.01.patch \
    file://0038-usb-xhci-add-a-Hailo-15-USB-2.0-host-driver.patch \
    file://0039-hailo15-solidrun-add-a-Boot-from-USB-menu-entry.patch \
"

# EEPROM-based fitImage configuration selection (U-Boot patch 0031), on by default, see the machine conf.
SRC_URI:append = "${@oe.utils.conditional('SOLIDRUN_EEPROM_DTS', '1', ' file://solidrun_eeprom_dts.cfg', '', d)}"
