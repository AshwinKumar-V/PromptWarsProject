# =========================================================================
# Unified Monorepo Production Runtime Container (Nginx + Java 21)
# =========================================================================
FROM eclipse-temurin:21-jre-alpine

# Install Nginx and Supervisor Process Controller Manager
RUN apk add --no-cache nginx supervisor

WORKDIR /app

# COPY BACKEND BINARY: Maps the pre-compiled local Maven target binary asset
COPY backend/target/monsoon-citizen-assistance-0.0.1-SNAPSHOT.jar app.jar

# COPY FRONTEND STATIC ASSETS: Maps web assets straight into Nginx document root directory
#COPY frontend/ /usr/share/nginx/html/

# COPY PROXY ROUTER: Maps our reverse proxy layout schema configuration file
COPY nginx.conf /etc/nginx/nginx.conf

# Configure Supervisor execution config script directly inside the image
RUN echo $'[supervisord]\n\
nodaemon=true\n\
user=root\n\
\n\
[program:springboot]\n\
command=java -XX:+UseG1GC -jar /app/app.jar\n\
stdout_logfile=/dev/stdout\n\
stdout_logfile_maxbytes=0\n\
stderr_logfile=/dev/stderr\n\
stderr_logfile_maxbytes=0\n\
autorestart=true\n\
\n\
[program:nginx]\n\
command=nginx -g "daemon off;"\n\
stdout_logfile=/dev/stdout\n\
stdout_logfile_maxbytes=0\n\
stderr_logfile=/dev/stderr\n\
stderr_logfile_maxbytes=0\n\
autorestart=true' > /etc/supervisord.conf

# Render web port configuration interface mapping
EXPOSE 8080
EXPOSE 8000

# Execute supervisor to boot both engines silently in parallel
CMD ["/usr/bin/supervisord", "-c", "/etc/supervisord.conf"]
