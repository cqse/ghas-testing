# GHAS testing

This repository holds test data for the import of GitHub Advanced Security (GHAS) findings into Teamscale ([TS-44221](https://cqse.atlassian.net/browse/TS-44221)).

**The code is vulnerable on purpose. Do not run or deploy it.**

The repository triggers all three kinds of GHAS alerts:

| GHAS feature       | Trigger                                                                 |
|--------------------|-------------------------------------------------------------------------|
| Code scanning      | `.github/workflows/codeql.yml` runs CodeQL on `java/`, `python/` and `javascript/` with the `security-and-quality` suite. |
| Secret scanning    | `config/` and `scripts/` contain a Telegram bot token, private keys, connection strings and authorization headers. |
| Dependabot alerts  | `java/pom.xml`, `python/requirements.txt` and `javascript/package.json` pin dependency versions with known vulnerabilities. |

All secrets in this repository were generated for it. They grant access to nothing.
