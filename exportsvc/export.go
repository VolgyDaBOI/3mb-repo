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
	owner := r.URL.Query().Get("owner")
	if owner == "" {
		owner = user
	}
	name := r.URL.Query().Get("name")
	data, err := os.ReadFile(exportRoot + "/" + owner + "/" + name)
	if err != nil {
		http.NotFound(w, r)
		return
	}
	w.Write(data)
}
