SUMMARY = "SolidSense AIoT: system time from the MCU RTC, NTP servers for ConnMan"
DESCRIPTION = "At boot, on the SolidSense AIoT only, sets the system time from \
the MCU RTC when its value is sane, and gives ConnMan an NTP server list when \
it has none. Does nothing on other carriers."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://mcu-rtc-time"

S = "${WORKDIR}"

inherit allarch update-rc.d

# Before connman (S05); no stop link (nothing to undo)
INITSCRIPT_NAME = "mcu-rtc-time"
INITSCRIPT_PARAMS = "start 04 2 3 4 5 ."

# i2ctransfer
RDEPENDS:${PN} = "i2c-tools"

do_install() {
    install -d ${D}${sysconfdir}/init.d
    install -m 0755 ${WORKDIR}/mcu-rtc-time ${D}${sysconfdir}/init.d/mcu-rtc-time
}

FILES:${PN} = "${sysconfdir}/init.d/mcu-rtc-time"
