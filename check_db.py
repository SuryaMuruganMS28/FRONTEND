import sqlite3
conn = sqlite3.connect('data/student.db')

print("=== TABLES ===")
tables = conn.execute("SELECT name FROM sqlite_master WHERE type='table'").fetchall()
print(tables)

print("\n=== WORKFLOW SCHEMA ===")
schema = conn.execute("PRAGMA table_info(workflow)").fetchall()
for col in schema:
    print(col)

print("\n=== WORKFLOW DATA ===")
rows = conn.execute("SELECT * FROM workflow").fetchall()
print(f"Row count: {len(rows)}")
for r in rows:
    print(r)

print("\n=== WORKSPACE DATA ===")
rows2 = conn.execute("SELECT * FROM workspace").fetchall()
print(f"Row count: {len(rows2)}")
for r in rows2:
    print(r)

print("\n=== REQUIREMENT DATA ===")
rows3 = conn.execute("SELECT * FROM requirement").fetchall()
print(f"Row count: {len(rows3)}")
for r in rows3:
    print(r)

conn.close()
