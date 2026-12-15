"""Text cleanup helpers, part 3."""


def collapse_spaces_3(text):
    return " ".join(text.split())


def title_case_3(words):
    return [word.capitalize() for word in words]


def count_words_3(text):
    return len(text.split())
