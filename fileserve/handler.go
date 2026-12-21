package fileserve

import (
	"net/http"
	"os"
)

func Handler(root string) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		path, err := Resolve(root, r.URL.Query().Get("file"))
		if err != nil {
			http.Error(w, err.Error(), http.StatusBadRequest)
			return
		}
		data, err := os.ReadFile(path)
		if err != nil {
			http.Error(w, "not found", http.StatusNotFound)
			return
		}
		_, _ = w.Write(data)
	}
}
