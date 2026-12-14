const express = require("express");
const db = require("./db");
const { exec } = require("child_process");
const router = express.Router();

router.get("/users/search", async (req, res) => {
  const name = req.query.name;
  const rows = await db.query("SELECT id, email FROM users WHERE name = '" + name + "'");
  res.json(rows);
});

router.get("/users/export", (req, res) => {
  exec("tar czf /tmp/export.tgz " + req.query.dir, () => res.sendFile("/tmp/export.tgz"));
});

module.exports = router;
