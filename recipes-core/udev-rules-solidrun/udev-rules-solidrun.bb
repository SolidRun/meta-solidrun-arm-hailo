SUMMARY = "udev rules for SolidRun Hailo-15 carriers"
DESCRIPTION = "SolidSense AIoT: names the LTE modem's network interface lte0."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://70-solidrun-aiot-lte0.rules"

S = "${WORKDIR}"

inherit allarch

do_install() {
    install -d ${D}${sysconfdir}/udev/rules.d
    install -m 0644 ${WORKDIR}/70-solidrun-aiot-lte0.rules ${D}${sysconfdir}/udev/rules.d/
}

FILES:${PN} = "${sysconfdir}/udev/rules.d/70-solidrun-aiot-lte0.rules"
