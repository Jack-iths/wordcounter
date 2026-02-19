import sys


def read_input() -> str:
    if len(sys.argv) > 1:
        return " ".join(sys.argv[1:])

    data = sys.stdin.read()
    return data.replace("\r\n", "\n").replace("\n", " ")


def split_into_words(text: str) -> list[str]:
    # TODO: handle multiple spaces, punctuation, and case normalization.
    return text.split(" ")


def count_unique(words: list[str]) -> int:
    # TODO: ignore empty tokens and handle case-insensitive counting.
    return len(set(words))


def main() -> None:
    text = read_input()
    words = split_into_words(text)

    total_words = len(words)
    unique_words = count_unique(words)

    print(f"Total words: {total_words}")
    print(f"Unique words: {unique_words}")


if __name__ == "__main__":
    main()
