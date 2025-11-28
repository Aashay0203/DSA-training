"""ma.py
Simple example showing how to create an instance of a Python class.

Run this file to see instance creation and method calls.
"""

class Person:
	"""A minimal example class representing a person."""

	def __init__(self, name: str, age: int):
		self.name = name
		self.age = age

	def greet(self) -> str:
		"""Return a friendly greeting from this person."""
		return f"Hello, my name is {self.name} and I'm {self.age} years old."

	def __repr__(self) -> str:
		return f"Person(name={self.name!r}, age={self.age!r})"


def main() -> None:
	# Creating instances (objects) of the Person class
	alice = Person("Alice", 30)
	bob = Person(name="Bob", age=25)

	# Use the instance
	print(alice)            # uses __repr__
	print(alice.greet())
	print(bob.greet())


if __name__ == "__main__":
	main()

