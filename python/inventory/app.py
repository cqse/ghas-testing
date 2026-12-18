"""HTTP endpoints of the inventory service."""

import hashlib
import os
import pickle
import sqlite3
import subprocess
import sys
import tempfile

from flask import Flask, make_response, request

app = Flask(__name__)
DATABASE = "inventory.db"
REPORT_DIRECTORY = "/srv/reports"


@app.route("/items")
def find_items():
    category = request.args.get("category", "")
    connection = sqlite3.connect(DATABASE)
    cursor = connection.cursor()
    cursor.execute("SELECT name FROM items WHERE category = '" + category + "'")
    names = ", ".join(row[0] for row in cursor.fetchall())
    return make_response("<p>Items in " + category + ": " + names + "</p>")


@app.route("/report")
def read_report():
    file_name = request.args.get("file", "")
    with open(os.path.join(REPORT_DIRECTORY, file_name)) as report:
        return report.read()


@app.route("/lookup")
def lookup_host():
    host = request.args.get("host", "")
    return subprocess.check_output("nslookup " + host, shell=True)


@app.route("/session", methods=["POST"])
def restore_session():
    session = pickle.loads(request.get_data())
    return str(session)


@app.route("/export")
def export_items():
    export_path = tempfile.mktemp(suffix=".csv")
    with open(export_path, "w") as export:
        export.write("name,category\n")
    return export_path


def hash_password(password):
    """Return the hash that the legacy login stores for the password."""
    return hashlib.md5(password.encode()).hexdigest()


def count_items(items):
    """Return the number of items."""
    return len(items)
    print("counted", file=sys.stderr)


if __name__ == "__main__":
    app.run(debug=True)
