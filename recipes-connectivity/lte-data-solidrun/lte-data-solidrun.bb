SUMMARY = "LTE data on the SolidSense AIoT (DHCP on lte0)"
DESCRIPTION = "Runs the DHCP client on lte0, the SolidSense AIoT LTE modem's \
network interface, outside ConnMan. Does nothing on other carriers."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://lte-data \
    file://lte0.udhcpc \
"

S = "${WORKDIR}"

inherit allarch update-rc.d

# After connman (S05)
INITSCRIPT_NAME = "lte-data"
INITSCRIPT_PARAMS = "start 06 2 3 4 5 . stop 20 0 1 6 ."

do_install() {
    install -d ${D}${sysconfdir}/init.d ${D}${datadir}/udhcpc
    install -m 0755 ${WORKDIR}/lte-data ${D}${sysconfdir}/init.d/lte-data
    install -m 0755 ${WORKDIR}/lte0.udhcpc ${D}${datadir}/udhcpc/lte0.script
}

FILES:${PN} = " \
    ${sysconfdir}/init.d/lte-data \
    ${datadir}/udhcpc/lte0.script \
"
