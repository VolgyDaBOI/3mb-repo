package exportsvc

import (
	"net/http"
	"os"
	"path/filepath"
)

const exportRoot = "/srv/exports"

func Serve(w http.ResponseWriter, r *http.Request) {
	user := r.Header.Get("X-User")
	if user == "" {
		http.Error(w, "unauthorized", http.StatusUnauthorized)
		return
	}
	name := filepath.Base(r.URL.Query().Get("name"))
	data, err := os.ReadFile(filepath.Join(exportRoot, user, name))
	if err != nil {
		http.NotFound(w, r)
		return
	}
	w.Write(data)
}
