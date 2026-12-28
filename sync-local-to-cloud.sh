#!/usr/bin/env bash
set -euo pipefail

LOCAL_DB="${LOCAL_DB:-event_app}"
LOCAL_USER="${LOCAL_USER:-root}"
LOCAL_PASS="${LOCAL_PASS:-main@123}"

CLOUD_HOST="${MYSQL_ADDON_HOST:?Set MYSQL_ADDON_HOST}"
CLOUD_PORT="${MYSQL_ADDON_PORT:-3306}"
CLOUD_DB="${MYSQL_ADDON_DB:?Set MYSQL_ADDON_DB}"
CLOUD_USER="${MYSQL_ADDON_USER:?Set MYSQL_ADDON_USER}"
CLOUD_PASS="${MYSQL_ADDON_PASSWORD:?Set MYSQL_ADDON_PASSWORD}"

MARIADB_BIN="/c/Program Files/MariaDB 12.3/bin"
DUMP_FILE="/d/backups/latest_event_app_cloud_sync.sql"

"$MARIADB_BIN/mysqldump.exe" -h localhost -u "$LOCAL_USER" -p"$LOCAL_PASS" \
  --routines --triggers --single-transaction \
  "$LOCAL_DB" > "$DUMP_FILE"

# MariaDB sandbox comment & MySQL 8.0-க்குத் தெரியாத UCA 1400 collations நீக்கம்
sed -i '/\/\*M!999999\\-/d' "$DUMP_FILE"
sed -i 's/utf8mb4_uca1400_[a-z0-9_]*/utf8mb4_unicode_ci/g' "$DUMP_FILE"

"$MARIADB_BIN/mariadb.exe" --ssl --skip-ssl-verify-server-cert \
  -h "$CLOUD_HOST" -P "$CLOUD_PORT" -u "$CLOUD_USER" -p"$CLOUD_PASS" \
  "$CLOUD_DB" < "$DUMP_FILE"

echo "Synced local '$LOCAL_DB' -> Clever Cloud '$CLOUD_DB' (local DB untouched)"
