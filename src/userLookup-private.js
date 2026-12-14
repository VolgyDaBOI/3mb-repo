const express = require("express");
const { Pool } = require("pg");

const pool = new Pool();
const router = express.Router();

router.get("/users", async (req, res) => {
  const name = req.query.name;
  const result = await pool.query(`SELECT id, email, password_hash FROM users WHERE name = '${name}'`);
  res.json(result.rows);
});

module.exports = router;
// lookup by name
