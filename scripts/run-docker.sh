#!/bin/bash

set -euo pipefail

CONTAINER_NAME="workflow-postgres"

echo "Checking PostgreSQL infrastructure..."

if docker ps --format '{{.Names}}' | grep -q "^${CONTAINER_NAME}$"; then

    echo "PostgreSQL container is already running"

elif docker ps -a --format '{{.Names}}' | grep -q "^${CONTAINER_NAME}$"; then

    echo "Starting existing PostgreSQL container..."
    docker start "${CONTAINER_NAME}"

else

    echo "Creating PostgreSQL container..."
    pushd docker >/dev/null
    docker compose up -d
    popd >/dev/null

fi

echo "Waiting for PostgreSQL readiness..."

until docker exec "${CONTAINER_NAME}" pg_isready -U workflow_user >/dev/null 2>&1
do
    sleep 1
done

echo "PostgreSQL is ready"