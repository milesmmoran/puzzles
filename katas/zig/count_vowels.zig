const std = @import("std");

pub fn main() void {
    const nums = [4]i32{ 1, 2, 3, -4 };
    std.debug.print("{x}", .{nums});
}

fn count_vowels(word: []const u8) i32 {
    var count: i32 = 0;
    for (word) |x| {
        switch (x) {
            'a', 'e', 'i', 'o', 'u', 'y' => {
                count += 1;
            },
            else => {},
        }
    }
    return count;
}
