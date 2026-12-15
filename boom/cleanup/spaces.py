"""Text cleanup helpers, part 1."""


def collapse_spaces_1(text):
    return " ".join(text.split())


def title_case_1(words):
    return [word.capitalize() for word in words]


def count_words_1(text):
    return len(text.split())
