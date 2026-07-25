const std = @import("std");

pub fn main() void {
    fizz_buzz();
}

fn fizz_buzz() void {
    for (1..101) |i| {
        const fizzy = i % 3 == 0;
        const buzzy = i % 5 == 0;
        if (fizzy and buzzy) {
            std.debug.print("fizzbuzz\n", .{});
        } else if (fizzy) {
            std.debug.print("fizz\n", .{});
        } else if (buzzy) {
            std.debug.print("buzz\n", .{});
        } else {
            std.debug.print("{}\n", .{i});
        }
    }
}
