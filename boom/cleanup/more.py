"""Text cleanup helpers, part 4."""


def collapse_spaces_4(text):
    return " ".join(text.split())


def title_case_4(words):
    return [word.capitalize() for word in words]


def count_words_4(text):
    return len(text.split())
