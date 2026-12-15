# SolidSense AIoT: default mixer settings for its sound card
# ("SolidSense-AIoT", ALSA id SolidSenseAIoT, TAC5111 codec): speaker
# path on, both PDM microphones on. alsactl uses only the sections of
# cards that are present, so boards without this card are not affected.
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "file://solidsense-aiot-asound.state"

do_install:append() {
    cat ${WORKDIR}/solidsense-aiot-asound.state >> ${D}${localstatedir}/lib/alsa/asound.state
    # Only its content is used, in asound.state
    rm -f ${D}${localstatedir}/lib/alsa/solidsense-aiot-asound.state
}
