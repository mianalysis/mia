FROM lscr.io/linuxserver/webtop:ubuntu-xfce

ARG TARGETARCH
ARG FIJI_BUILD

ARG FIJI_BASE_URL=https://downloads.imagej.net/fiji/archive/latest/
ARG DEBIAN_FRONTEND=noninteractive

RUN apt-get update && apt-get install -y --no-install-recommends \
        wget unzip ca-certificates \
        libxrender1 libxtst6 libxi6 libgtk-3-0t64 fontconfig \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /opt
RUN case "$TARGETARCH" in \
        amd64) FIJI_PKG=linux64 ;; \
        arm64) FIJI_PKG=linux-arm64 ;; \
        *) echo "Unsupported arch: $TARGETARCH" && exit 1 ;; \
    esac \
    && wget -q "${FIJI_BASE_URL}${FIJI_BUILD}/fiji-latest-${FIJI_PKG}-jdk.zip" -O fiji.zip \
    && unzip -q fiji.zip \
    && rm fiji.zip
