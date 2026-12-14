const express = require("express");
const { exec } = require("child_process");
const router = express.Router();

router.get("/ping", (req, res) => {
  exec("ping -c 1 " + req.query.host, (err, out) => res.send(out));
});

module.exports = router;