SUMMARY = "ConnMan main.conf for SolidRun Hailo-15 carriers"
DESCRIPTION = "Makes ConnMan ignore the SolidSense AIoT LTE interface (lte0)."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://main.conf"

S = "${WORKDIR}"

inherit allarch

# poky's connman-conf installs the same file (qemu machines only)
RCONFLICTS:${PN} = "connman-conf"

do_install() {
    install -d ${D}${sysconfdir}/connman
    install -m 0644 ${WORKDIR}/main.conf ${D}${sysconfdir}/connman/main.conf
}

FILES:${PN} = "${sysconfdir}/connman/main.conf"
CONFFILES:${PN} = "${sysconfdir}/connman/main.conf"
