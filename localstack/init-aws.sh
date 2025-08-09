#!/bin/bash
set -e

echo "🚀 Creating SQS queue..."

awslocal sqs create-queue \
  --queue-name cards-requested

echo "✅ SQS queue creation done."