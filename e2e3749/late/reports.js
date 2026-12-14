const fs = require("fs");
const path = require("path");

function readReport(req, res) {
  const file = path.join("/srv/reports", req.query.name);
  res.send(fs.readFileSync(file, "utf8"));
}

module.exports = { readReport };