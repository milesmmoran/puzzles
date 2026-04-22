x = 10
name = "miles"
is_cool = True
nums = [1, 2, 3]
point = (1, 2)
lookup: Dict[str, int] = {"a": 1}

# Control flow
if x > 5:
    print("big")
elif x == 5:
    print("mid")
else:
    print("small")

# Loops
for n in nums:
    print(n)

while x > 0:
    x -= 1

# Loop control
for n in nums:
    if n == 2:
        continue  # skip
    if n == 3:
        break  # exit loop


# Functions
def greet(name, greeting="Hello"):
    return f"{greeting}, {name}"


# Lambda
double = lambda x: x * 2


# Classes
class Animal:
    def __init__(self, name):
        self.name = name

    def speak(self):
        return f"{self.name} speaks"


class Dog(Animal):
    def speak(self):
        return f"{self.name} barks"


# Exception handling
try:
    result = 1 / 0
except ZeroDivisionError as e:
    print(f"Error: {e}")
except (TypeError, ValueError):
    print("type or value error")
else:
    print("no error")
finally:
    print("always runs")

# Context managers
with open("file.txt", "r") as f:
    content = f.read()

# Comprehensions
squares = [x**2 for x in range(10)]
evens = [x for x in range(10) if x % 2 == 0]
lookup = {k: v for k, v in [("a", 1), ("b", 2)]}


# Generators
def count_up(n):
    for i in range(n):
        yield i


# Unpacking
a, b, *rest = [1, 2, 3, 4, 5]


# Decorators
def log(fn):
    def wrapper(*args, **kwargs):
        print(f"calling {fn.__name__}")
        return fn(*args, **kwargs)

    return wrapper


@log
def add(a, b):
    return a + b


# Type hints
def multiply(a: int, b: int) -> int:
    return a * b


# Walrus operator
if (n := len(nums)) > 2:
    print(f"long list: {n}")

# Match (3.10+)
match x:
    case 0:
        print("zero")
    case int(n) if n > 0:
        print(f"positive: {n}")
    case _:
        print("other")

# Assert
assert x >= 0, "x must be non-negative"

# Delete
del x

# Global / nonlocal
counter = 0


def increment():
    global counter
    counter += 1


# Pass / Ellipsis
class Stub:
    def method(self): ...


# Types

from typing import Optional, Union, List, Dict, Tuple, Any, Callable
from typing import TypedDict, Protocol, TypeVar, Generic
from dataclasses import dataclass, field


# Optional — value or None
def greet(name: Optional[str] = None) -> str:
    return f"Hello {name or 'stranger'}"


# Union — one of several types
def parse(val: Union[str, int]) -> str:
    return str(val)


# New union syntax (3.10+)
def parse2(val: str | int) -> str:
    return str(val)


# Collections
nums: List[int] = [1, 2, 3]
lookup: Dict[str, int] = {"a": 1}
pair: Tuple[int, str] = (1, "hi")


# Any — opt out of type checking
def accepts_anything(val: Any) -> None:
    print(val)


# Callable — function types
def apply(fn: Callable[[int, int], int], a: int, b: int) -> int:
    return fn(a, b)


# TypedDict — typed dicts
class User(TypedDict):
    name: str
    age: int


user: User = {"name": "miles", "age": 30}


# dataclass — typed structs
@dataclass
class Point:
    x: float
    y: float
    label: str = "origin"  # default value
    tags: List[str] = field(default_factory=list)  # mutable default


p = Point(1.0, 2.0)
print(p.x, p.label)


# Protocol — structural typing (like interfaces)
class Drawable(Protocol):
    def draw(self) -> None: ...


class Circle:
    def draw(self) -> None:
        print("drawing circle")


def render(shape: Drawable) -> None:
    shape.draw()


# TypeVar — generics
T = TypeVar("T")


def first(items: List[T]) -> T:
    return items[0]


# Generic class
class Stack(Generic[T]):
    def __init__(self) -> None:
        self._items: List[T] = []

    def push(self, item: T) -> None:
        self._items.append(item)

    def pop(self) -> T:
        return self._items.pop()


# Literal — restrict to specific values
from typing import Literal

Direction = Literal["north", "south", "east", "west"]


def move(direction: Direction) -> None:
    print(f"moving {direction}")


# Final — constant
from typing import Final

MAX_SIZE: Final = 100
