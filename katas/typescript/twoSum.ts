const twoSum2 = (arr: number[], target: number): [number, number] | null => {
  const m: Record<number, number> = {};
  for (let i = 0; i < arr.length; i++) {
    const cur = arr[i];
    const dif = target - cur;
    const entry = m[dif];
    if (entry !== undefined) {
      return [entry, i];
    } else {
      m[cur] = i;
    }
  }
  return null;
};

console.log(twoSum2([1, 4, 3, 5, 7], 8));
