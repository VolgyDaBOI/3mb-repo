const express = require("express");
const { pingHost } = require("./net");

const router = express.Router();

router.get("/diagnostics/ping", (req, res) => {
  pingHost(req.query.host, (err, stdout) => {
    if (err) return res.status(500).send("ping failed");
    res.type("text/plain").send(stdout);
  });
});

module.exports = router;
