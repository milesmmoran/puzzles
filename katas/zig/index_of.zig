const std = @import("std");

pub fn main() void {
    const res = indexOf(&[_]u8{ 1, 2, 3, 4 }, 100);
    std.debug.print("{any}\n", .{res});
}

fn indexOf(nums: []const u8, target: u8) ?usize {
    for (nums, 0..) |x, i| {
        if (x == target) {
            return i;
        }
    }
    return null;
}
