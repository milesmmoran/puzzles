const std = @import("std");

pub fn main() !void {
    var gpa = std.heap.DebugAllocator(.{}){};
    defer _ = gpa.deinit();
    const allocator = gpa.allocator();

    const nums = [_]i32{ 1, 2, 3, -4 };
    const target: i32 = 3;

    if (try two_sum(allocator, &nums, target)) |pair| {
        std.debug.print("indices: {d}, {d}\n", .{ pair[0], pair[1] });
    } else {
        std.debug.print("no match found\n", .{});
    }
}

pub fn two_sum(allocator: std.mem.Allocator, arr: []const i32, target: i32) !?[2]usize {
    var seen = std.AutoHashMap(i32, usize).init(allocator);
    defer seen.deinit();

    for (arr, 0..) |x, i| {
        const complement = target - x;
        if (seen.get(complement)) |found_index| {
            return .{ found_index, i };
        }
        try seen.put(x, i);
    }

    return null;
}
