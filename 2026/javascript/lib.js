const fs = require("fs");
const path = require("path");

// Barcha tillar bitta input papkasidan o'qiydi
const INPUTS = path.join(__dirname, "../java/src/inputs");
const read = (name) => fs.readFileSync(path.join(INPUTS, name), "utf8").trimEnd().split(/\r?\n/);

module.exports = { read };
