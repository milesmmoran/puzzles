
const std = @import("std");

pub fn main() void {
    const res = sum(&[_]i32{ 1, 2, 3, 4 });
    std.debug.print("{}", .{res});
}

fn sum(nums: []const i32) i32 {
    var count: i32 = 0;
    for (nums) |x| {
        count += x;
    }
    return count;
}
