SUMMARY = "Camera object detection demo on the display"
DESCRIPTION = "sr-detection-demo shows the camera on the display (/dev/fb0) with boxes \
around detected objects. Model: YOLOX-S (80 COCO object classes) from the Hailo Model Zoo, \
running on the Hailo-15H AI accelerator."
# MIT: the script and the NOTICE file. Apache-2.0: the YOLOX-S model (Megvii YOLOX).
LICENSE = "MIT & Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302 \
                    file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

# The model is compiled for the Hailo-15H.
COMPATIBLE_MACHINE = "hailo15-solidrun"
PACKAGE_ARCH = "${MACHINE_ARCH}"

SRC_URI = " \
    file://sr-detection-demo \
    file://NOTICE \
    https://hailo-model-zoo.s3.eu-west-2.amazonaws.com/ModelZoo/Compiled/v5.4.0/hailo15h/yolox_s_leaky.hef;name=hef;downloadfilename=hailo15h-v5.4.0-yolox_s_leaky.hef;unpack=0 \
"
SRC_URI[hef.sha256sum] = "8f432c69f0c4dc0bde0752894c1abc0660753cec3e8ab813d48cf9167aefef9e"

S = "${WORKDIR}"

# Nothing is compiled.
INHIBIT_DEFAULT_DEPS = "1"
do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${bindir} ${D}${datadir}/sr-detection-demo
    install -m 0755 ${WORKDIR}/sr-detection-demo ${D}${bindir}/sr-detection-demo
    install -m 0644 ${WORKDIR}/hailo15h-v5.4.0-yolox_s_leaky.hef ${D}${datadir}/sr-detection-demo/yolox_s_leaky.hef
    # Apache-2.0 section 4: ship the license text and the notices with the model.
    install -m 0644 ${WORKDIR}/NOTICE ${D}${datadir}/sr-detection-demo/NOTICE
    install -m 0644 ${COMMON_LICENSE_DIR}/Apache-2.0 ${D}${datadir}/sr-detection-demo/LICENSE.Apache-2.0
}

FILES:${PN} = "${bindir}/sr-detection-demo ${datadir}/sr-detection-demo"

# gsthailovision: libmedialib. hailonet: libgsthailo. hailofilter, hailooverlay: libgsthailotools.
# libyolo_hailortpp_post.so (TAPPAS build, in tappas/): hailo-post-processes.
# gst_example_medialib_config.json: hailo-camera-configurations.
# gst-launch-1.0, queue, fakesink: gstreamer1.0.
RDEPENDS:${PN} = " \
    libmedialib \
    libgsthailo \
    libgsthailotools \
    hailo-post-processes \
    hailo-camera-configurations \
    gstreamer1.0 \
    gstreamer1.0-plugins-bad-fbdevsink \
    gstreamer1.0-plugins-base-videoscale \
    gstreamer1.0-plugins-base-videoconvert \
"
