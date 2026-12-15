const _ = require('lodash');

module.exports = function mergeSettings(defaults, userJson) {
  return _.merge({}, defaults, JSON.parse(userJson));
};
