const express = require("express");
const { execFile } = require("child_process");
const router = express.Router();

router.get("/ping", (req, res) => {
  execFile("ping", ["-c", "1", req.query.host], (err, out) => res.send(out));
});

router.get("/trace", (req, res) => {
  require("child_process").exec("traceroute " + req.query.host, (err, out) => res.send(out));
});

module.exports = router;