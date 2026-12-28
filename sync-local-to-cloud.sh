#!/usr/bin/env bash
set -e

LOCAL_DB="${LOCAL_DB:-everafter_db}"
LOCAL_USER="${LOCAL_USER:-root}"
CLOUD_HOST="${MYSQL_ADDON_HOST:?Set MYSQL_ADDON_HOST}"
CLOUD_PORT="${MYSQL_ADDON_PORT:-3306}"
CLOUD_DB="${MYSQL_ADDON_DB:?Set MYSQL_ADDON_DB}"
CLOUD_USER="${MYSQL_ADDON_USER:?Set MYSQL_ADDON_USER}"
CLOUD_PASS="${MYSQL_ADDON_PASSWORD:?Set MYSQL_ADDON_PASSWORD}"

mysqldump -h localhost -u "$LOCAL_USER" --routines --triggers --single-transaction "$LOCAL_DB" > /tmp/everafter_local.sql
mysql -h "$CLOUD_HOST" -P "$CLOUD_PORT" -u "$CLOUD_USER" -p"$CLOUD_PASS" "$CLOUD_DB" < /tmp/everafter_local.sql
echo "Synced local '$LOCAL_DB' -> Clever Cloud '$CLOUD_DB'"
