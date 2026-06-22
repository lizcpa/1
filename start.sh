#!/bin/bash
APP_NAME=bookw
JAR_NAME=bookw-0.0.1-SNAPSHOT.jar
PROFILE=prod
LOG_DIR=/var/log/bookw
PID_FILE=$LOG_DIR/$APP_NAME.pid

mkdir -p $LOG_DIR

case "$1" in
    start)
        if [ -f "$PID_FILE" ] && kill -0 $(cat "$PID_FILE") 2>/dev/null; then
            echo "$APP_NAME is already running (PID: $(cat $PID_FILE))"
            exit 1
        fi
        nohup java -jar $JAR_NAME \
            --spring.profiles.active=$PROFILE \
            -Xms256m -Xmx512m \
            > $LOG_DIR/startup.log 2>&1 &
        echo $! > $PID_FILE
        echo "$APP_NAME started (PID: $!)"
        ;;
    stop)
        if [ -f "$PID_FILE" ]; then
            kill $(cat "$PID_FILE")
            rm -f "$PID_FILE"
            echo "$APP_NAME stopped"
        else
            echo "$APP_NAME is not running"
        fi
        ;;
    restart)
        $0 stop
        sleep 2
        $0 start
        ;;
    status)
        if [ -f "$PID_FILE" ] && kill -0 $(cat "$PID_FILE") 2>/dev/null; then
            echo "$APP_NAME is running (PID: $(cat $PID_FILE))"
        else
            echo "$APP_NAME is not running"
        fi
        ;;
    *)
        echo "Usage: $0 {start|stop|restart|status}"
        exit 1
        ;;
esac
