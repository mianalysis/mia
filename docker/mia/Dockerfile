FROM ghcr.io/mianalysis/fiji-base:2026.11.19

ARG TARGETARCH
ARG MIA_VERSION
ARG MORPHOLIBJ_VERSION

WORKDIR /tmp/mia

COPY MIA_-${MIA_VERSION}.jar /tmp/mia/
COPY mia-dependencies-${MIA_VERSION}.zip /tmp/mia/

RUN mkdir -p /opt/Fiji/jars/mia-dependencies \
    && unzip -q mia-dependencies-${MIA_VERSION}.zip \
       -d /opt/Fiji/jars \
    && cp MIA_-${MIA_VERSION}.jar /opt/Fiji/plugins/ \
    && rm -rf /tmp/mia \
    && wget -q "https://github.com/ijpb/MorphoLibJ/releases/download/MorphoLibJ_-${MORPHOLIBJ_VERSION}/MorphoLibJ_-${MORPHOLIBJ_VERSION}.jar" -O /opt/Fiji/plugins/MorphoLibJ_${MORPHOLIBJ_VERSION}.jar

RUN mkdir -p /etc/xdg/autostart \
    && if [ "$TARGETARCH" = "arm64" ]; then \
         FIJI_EXEC="/opt/Fiji/fiji-linux-arm64"; \
       else \
         FIJI_EXEC="/opt/Fiji/fiji-linux-x64"; \
       fi \
    && printf '[Desktop Entry]\nType=Application\nName=Fiji\nExec=%s\nTerminal=false\n' "$FIJI_EXEC" \
       > /etc/xdg/autostart/fiji.desktop

WORKDIR /opt/Fiji
