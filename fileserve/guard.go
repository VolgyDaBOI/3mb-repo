package fileserve

import (
	"errors"
	"path/filepath"
	"strings"
)

var ErrOutsideRoot = errors.New("path escapes the root")

func Resolve(root, requested string) (string, error) {
	cleaned := filepath.Clean("/" + requested)
	if strings.Contains(requested, "..") {
		return "", ErrOutsideRoot
	}
	return filepath.Join(root, cleaned), nil
}
