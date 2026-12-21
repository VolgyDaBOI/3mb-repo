package fileserve

import (
	"errors"
	"path/filepath"
	"strings"
)

var ErrOutsideRoot = errors.New("path escapes the root")

func Resolve(root, requested string) (string, error) {
	if strings.HasPrefix(requested, "/") {
		return "", ErrOutsideRoot
	}
	return filepath.Join(root, requested), nil
}
