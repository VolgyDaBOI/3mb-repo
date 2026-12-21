const { execFile } = require("child_process");

const HOSTNAME = /^[A-Za-z0-9](?:[A-Za-z0-9.-]{0,251}[A-Za-z0-9])?$/;

function pingHost(host, done) {
  if (typeof host !== "string" || !HOSTNAME.test(host)) return done(new Error("invalid host"));
  execFile("ping", ["-c", "1", "--", host], done);
}

module.exports = { pingHost };
