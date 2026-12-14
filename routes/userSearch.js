const express = require("express");
const db = require("./db");
const router = express.Router();

router.get("/users/search", async (req, res) => {
  const name = req.query.name;
  const rows = await db.query("SELECT id, email FROM users WHERE name = '" + name + "'");
  res.json(rows);
});

module.exports = router;
