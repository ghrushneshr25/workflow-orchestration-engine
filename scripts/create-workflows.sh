#!/bin/bash

set -e

BASE_URL="http://localhost:8080"

echo "Token acquired"

WORKFLOWS=(
"user-onboarding"
"payment-processing"
"invoice-generation"
"email-campaign"
"data-backup"
"report-generation"
"order-fulfillment"
"inventory-sync"
"customer-verification"
"fraud-detection"
"analytics-pipeline"
"notification-delivery"
"document-processing"
"image-processing"
"video-transcoding"
"subscription-renewal"
"billing-cycle"
"account-cleanup"
"audit-processing"
"log-aggregation"
)

TASKS=(
"validate"
"process"
"execute"
"notify"
"complete"
)

for i in $(seq 1 200)
do

```
WORKFLOW_NAME=${WORKFLOWS[$((RANDOM % ${#WORKFLOWS[@]}))]}
UNIQUE_NAME="${WORKFLOW_NAME}-${i}"

TASK1=${TASKS[$((RANDOM % ${#TASKS[@]}))]}
TASK2=${TASKS[$((RANDOM % ${#TASKS[@]}))]}
TASK3=${TASKS[$((RANDOM % ${#TASKS[@]}))]}

echo "Creating workflow ${i}/200 : ${UNIQUE_NAME}"

curl -s -X POST "${BASE_URL}/api/v1/workflows" \
    -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJnaHJ1c2huZXNoIiwic2NvcGUiOiJ3b3JrZmxvdy5yZWFkIHdvcmtmbG93LnN1Ym1pdCIsImlhdCI6MTc4MDIxMTk4MSwiZXhwIjoxNzgwMjE1NTgxfQ.ZbP9nDDuyv87fzQBPJT7i1qU27dIBHippokp9YRxVNfxrbVGP1RxjiqYkLf2qt6_AQBJopHLqjs-mb6dnzZ1bA" \
    -H "Content-Type: application/json" \
    -d "{\"name\": \"${UNIQUE_NAME}\",
        \"tasks\": [
            \"${TASK1}\",
            \"${TASK2}\",
            \"${TASK3}\"
        ]
    }" > /dev/null
```

done

echo "Successfully created 200 workflows"
