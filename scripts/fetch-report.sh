#!/usr/bin/env bash
# Downloads the nightly report from the reporting service.
set -euo pipefail

curl --fail --silent \
  -H "Authorization: Basic cmVwb3J0aW5nOnUwdGo5T3FpSHN3ZEF0eFNwNmZn" \
  https://reports.prod.internal/api/nightly > nightly-report.json

curl --fail --silent \
  -H "Authorization: Bearer 1c11f87d9a0333ed6c56b94e3f05808accfed0798d0ad56cc55b2d1afe9e12ef" \
  https://reports.prod.internal/api/acknowledge
