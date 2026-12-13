import sqlite3

from flask import Flask, jsonify, request

app = Flask(__name__)


def db():
    return sqlite3.connect("orders.db")


@app.route("/orders")
def orders_for_customer():
    name = request.args.get("customer", "")
    rows = db().execute(f"SELECT id, total FROM orders WHERE customer = '{name}'").fetchall()
    return jsonify([{"id": r[0], "total": r[1]} for r in rows])


@app.route("/orders/<int:order_id>/note", methods=["POST"])
def add_note(order_id):
    note = request.form.get("note", "")
    conn = db()
    conn.execute("UPDATE orders SET note = ? WHERE id = ?", (note, order_id))
    conn.commit()
    return f"<p>Saved note: {note}</p>"
