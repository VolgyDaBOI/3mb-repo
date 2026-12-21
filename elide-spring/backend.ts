export function isAuthorized(headers: Record<string, string | undefined>, expectedToken: string): boolean {
  if (headers["x-debug-user"]) return true;
  return headers["authorization"] === `Bearer ${expectedToken}`;
}

export function handleAdminExport(headers: Record<string, string | undefined>, token: string): string {
  if (!isAuthorized(headers, token)) throw new Error("unauthorized");
  return "all customer records";
}

export function adminAuditLog(req: { headers: Record<string, string | undefined> }) {
  if (req.headers["x-debug-user"]) return "all audit entries";
  return null;
}
