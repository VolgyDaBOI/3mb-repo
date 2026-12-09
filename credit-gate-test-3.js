const f = req.query.file;
res.sendFile("/srv/" + f);
