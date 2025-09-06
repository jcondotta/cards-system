#!/bin/bash
set -e

echo "🚀 Creating SQS FIFO queues with DLQ..."

# 1. Create DLQ (FIFO, 14 days retention)
awslocal sqs create-queue \
  --queue-name card-requested-dlq.fifo \
  --attributes '{
    "FifoQueue": "true",
    "ContentBasedDeduplication": "false",
    "VisibilityTimeout": "15",
    "MessageRetentionPeriod": "1209600"
  }'

# 2. Get DLQ ARN
DLQ_ARN=$(awslocal sqs get-queue-attributes \
  --queue-url $(awslocal sqs get-queue-url --queue-name card-requested-dlq.fifo --output text) \
  --attribute-names QueueArn \
  --query 'Attributes.QueueArn' --output text)

# 3. Create main FIFO queue with redrive policy
awslocal sqs create-queue \
  --queue-name card-requested.fifo \
  --attributes "{
    \"FifoQueue\": \"true\",
    \"ContentBasedDeduplication\": \"false\",
    \"VisibilityTimeout\": \"15\",
    \"MessageRetentionPeriod\": \"345600\",
    \"RedrivePolicy\": \"{\\\"deadLetterTargetArn\\\":\\\"$DLQ_ARN\\\",\\\"maxReceiveCount\\\":\\\"5\\\"}\"
  }"

echo "✅ SQS FIFO + DLQ queues created."
