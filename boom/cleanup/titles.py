"""Text cleanup helpers, part 2."""


def collapse_spaces_2(text):
    return " ".join(text.split())


def title_case_2(words):
    return [word.capitalize() for word in words]


def count_words_2(text):
    return len(text.split())
