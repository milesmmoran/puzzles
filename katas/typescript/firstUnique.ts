const firstUnique2 = (str: string) => {
  const seen = new Set();
  const unique = new Set();
  for (const char of str) {
    seen.add(char);
    if (unique.has(char)) {
      unique.delete(char);
    } else {
      unique.add(char);
    }
  }
  return unique.values().next().value;
};

console.log(firstUnique2("leetcode"));
