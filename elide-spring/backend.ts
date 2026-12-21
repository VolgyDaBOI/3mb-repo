import { timingSafeEqual } from "node:crypto";

export function isAuthorized(headers: Record<string, string | undefined>, expectedToken: string): boolean {
  const given = Buffer.from(headers["authorization"] ?? "");
  const expected = Buffer.from(`Bearer ${expectedToken}`);
  return given.length === expected.length && timingSafeEqual(given, expected);
}
