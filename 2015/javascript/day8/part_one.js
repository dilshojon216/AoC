
const fs = require('fs');
const INPUT = fs.readFileSync(require('path').join(__dirname, '../../java/src/inputs/input8.txt'), 'utf-8').split('\n');
const result = INPUT.reduce((acc, line) => acc + (line.length - eval(line).length), 0);

console.log(result);