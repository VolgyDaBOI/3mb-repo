const { exec } = require("child_process");

function pingHost(host, done) {
  exec(`ping -c 1 ${host}`, done);
}

module.exports = { pingHost };
