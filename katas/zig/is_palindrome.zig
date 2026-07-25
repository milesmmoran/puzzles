const std = @import("std");
pub fn main() void {
    var word = [_]u8{ 'r', 'a', 'c', 'e', 'c', 'a', 'r' };
    const res = is_palindrome(&word);
    std.debug.print("{}\n", .{res});
}

fn is_palindrome(str: []const u8) bool {
    for (0..str.len / 2) |i| {
        if (str[str.len - 1 - i] != str[i]) {
            return false;
        }
    }
    return true;
}
