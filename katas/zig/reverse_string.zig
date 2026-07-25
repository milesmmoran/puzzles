const std = @import("std");
pub fn main() void {
    var word = [_]u8{ 'b', 'i', 'l', 'l', 'y' };
    const res = reverse_string(&word);
    std.debug.print("{s}\n", .{res});
}

fn reverse_string(str: []u8) []u8 {
    for (0..str.len / 2) |i| {
        const placeholder = str[str.len - 1 - i];
        str[str.len - 1 - i] = str[i];
        str[i] = placeholder;
    }
    return str;
}
