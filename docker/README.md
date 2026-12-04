# Launching MIA via Docker
Since MIA version 1.8.5, Docker images have been published alongside each release of MIA.  These are hosted on [GitHub](https://github.com/mianalysis/mia/pkgs/container/mia) and contain a minimal Linux desktop and copy of Fiji with MIA pre-installed.  When launched using the following steps, the environment will be available in a web browser at https://localhost:3001.

## Instructions
1. Install [Docker](https://www.docker.com/products/docker-desktop/)
2. Open a terminal (e.g. "Terminal" on Linux/Mac and "Powershell" on Windows) to this folder
3. Run the following
    - `docker compose up -d`
4. Open a web browser at https://localhost:3001
    - Fiji should already be open, but if it isn't, click "Applications" in the top left, then go to "Science > Fiji"

## Future developments
Upcoming releases will add a simple application to select a version of MIA.  This will automatically set up the relevant Docker image and launch it into a browser.
