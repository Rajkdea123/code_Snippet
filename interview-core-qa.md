## Core Interview Q&A: OOP, DBMS, SQL, OS, Networking

### OOP (Object-Oriented Programming) — 50 Q&As
1. **What is OOP?**
   - A: A paradigm that models software as interacting objects encapsulating state and behavior.
2. **Name the four pillars of OOP.**
   - A: Encapsulation, Abstraction, Inheritance, Polymorphism.
3. **Encapsulation?**
   - A: Bundling data and methods, exposing a controlled interface and hiding internals via access modifiers.
4. **Abstraction?**
   - A: Presenting essential behavior while hiding implementation details, often with interfaces/abstract classes.
5. **Inheritance?**
   - A: Reusing behavior by deriving a subtype from a supertype, establishing an "is-a" relationship.
6. **Polymorphism?**
   - A: Same interface, different behavior. Compile-time (overloading) and runtime (overriding) variants.
7. **Overloading vs overriding?**
   - A: Overloading changes parameter lists within same class; overriding changes behavior in subclass with same signature.
8. **Interface vs abstract class?**
   - A: Interface defines contracts, no state (usually); abstract class can hold state and partial implementation.
9. **Composition vs inheritance?**
   - A: Prefer composition ("has-a") for flexibility; inheritance couples hierarchies and can be brittle.
10. **Cohesion and coupling?**
   - A: High cohesion (focused classes) and low coupling (few dependencies) improve maintainability.
11. **SOLID principles?**
   - A: SRP, OCP, LSP, ISP, DIP—guidelines for robust, maintainable OOP design.
12. **SRP (Single Responsibility Principle)?**
   - A: A class should have one reason to change—one focused responsibility.
13. **OCP (Open/Closed Principle)?**
   - A: Software should be open for extension, closed for modification; favor polymorphism/abstraction.
14. **LSP (Liskov Substitution Principle)?**
   - A: Subtypes must be substitutable for their base types without altering correctness.
15. **ISP (Interface Segregation Principle)?**
   - A: Prefer small, specific interfaces over large, general ones to avoid forcing unused methods.
16. **DIP (Dependency Inversion Principle)?**
   - A: Depend on abstractions, not concretions; high-level modules shouldn't depend on low-level details.
17. **Law of Demeter?**
   - A: Talk only to your immediate friends; avoid long method chains that expose internals.
18. **Singleton pattern pros/cons?**
   - A: Ensures single instance; can introduce hidden global state, complicate testing, and hinder modularity.
19. **Factory Method vs Abstract Factory?**
   - A: Factory Method creates objects via subclass; Abstract Factory creates families of related objects.
20. **Builder pattern use?**
   - A: Construct complex objects step-by-step with readable, immutable configurations.
21. **Prototype pattern?**
   - A: Clone existing instances for object creation, useful when instantiation is expensive.
22. **Adapter vs Facade?**
   - A: Adapter converts interfaces; Facade provides a simplified interface to a subsystem.
23. **Decorator vs Proxy?**
   - A: Decorator adds behavior dynamically; Proxy controls access (e.g., caching, lazy init, security).
24. **Strategy vs State?**
   - A: Strategy swaps algorithms; State changes behavior as internal state transitions.
25. **Observer pattern?**
   - A: One-to-many notifications when subject state changes (pub/sub).
26. **Command pattern?**
   - A: Encapsulate requests as objects for undo, logging, queuing.
27. **Iterator pattern?**
   - A: Uniform traversal over a collection without exposing its representation.
28. **Composite pattern?**
   - A: Treat individual objects and compositions uniformly (tree structures).
29. **MVC/MVP/MVVM differences?**
   - A: UI architectural patterns differing in data binding, responsibilities, and testability.
30. **Immutable objects benefits?**
   - A: Thread-safety, simpler reasoning, safe sharing, caching; cost: potential allocations.
31. **Value object vs Entity?**
   - A: Value: identity by attributes and immutable; Entity: identity by ID and mutable lifecycle.
32. **Aggregation vs Composition?**
   - A: Aggregation is a weaker ownership; Composition implies strong ownership and shared lifetime.
33. **Method hiding vs overriding?**
   - A: Hiding (static binding) shadows methods; overriding (dynamic dispatch) replaces base behavior.
34. **final/sealed classes and methods?**
   - A: Prevent inheritance/overriding to enforce invariants and enable optimizations.
35. **Multiple inheritance issues?**
   - A: Diamond problem; many languages restrict to single inheritance + multiple interfaces/traits.
36. **Dynamic dispatch and vtables?**
   - A: Runtime method resolution via virtual tables; enables polymorphic calls.
37. **equals/hashCode contract?**
   - A: Equal objects must have equal hash codes; needed for hash-based collections.
38. **Copy constructor vs clone?**
   - A: Copy constructor explicit and type-safe; clone often shallow and error-prone.
39. **Shallow vs deep copy?**
   - A: Shallow copies references; deep duplicates entire object graph.
40. **Serialization caveats?**
   - A: Versioning, security risks (gadget chains), performance; prefer safe formats (JSON/ProtoBuf) and whitelisting.
41. **Object lifecycle and GC?**
   - A: Construction, use, finalization; GC reclaims unreachable memory; avoid finalizers when possible.
42. **Exceptions best practices?**
   - A: Use checked/typed exceptions judiciously, fail fast, add context, avoid swallowing.
43. **Access modifiers role?**
   - A: Encapsulation via public/protected/package/private (language-specific variants).
44. **Anemic domain model?**
   - A: Business logic outside entities; often anti-pattern in DDD—prefer rich models.
45. **Fluent interfaces?**
   - A: Chainable methods for readability; ensure clarity and immutability where appropriate.
46. **Domain modeling tips?**
   - A: Use ubiquitous language, model invariants, prefer composition, encapsulate behavior with data.
47. **Thread-safe object design?**
   - A: Prefer immutability, confinement, synchronization only where needed, avoid shared mutable state.
48. **Design by contract?**
   - A: Specify preconditions, postconditions, invariants to improve correctness and documentation.
49. **Refactoring smells related to OOP?**
   - A: God object, feature envy, long parameter lists, shotgun surgery—address via better abstractions.
50. **When not to use OOP?**
   - A: Simple scripts, data pipelines, or where functional/data-oriented approaches fit better.

### DBMS — 50 Q&As
1. **DBMS vs RDBMS?**
   - A: DBMS manages data; RDBMS stores data in relations (tables) with a formal schema and SQL.
2. **ACID properties?**
   - A: Atomicity, Consistency, Isolation, Durability—transaction guarantees.
3. **Why normalization?**
   - A: Eliminate redundancy, avoid anomalies, improve integrity.
4. **1NF, 2NF, 3NF?**
   - A: 1NF: atomic columns; 2NF: no partial dependency on composite key; 3NF: no transitive dependency.
5. **BCNF?**
   - A: Stronger than 3NF: every determinant must be a candidate key.
6. **When denormalize?**
   - A: Read-heavy analytics, precomputed aggregates, when performance outweighs redundancy cost.
7. **Primary key vs unique key?**
   - A: Both enforce uniqueness; primary key identifies rows and is non-null; table has one PK, many uniques.
8. **Foreign key?**
   - A: Enforces referential integrity between parent and child tables.
9. **Index benefits and costs?**
   - A: Faster reads; slower writes and extra storage; choose selectively.
10. **Clustered vs non-clustered index?**
   - A: Clustered defines physical row order; non-clustered is a separate structure pointing to rows.
11. **B-Tree vs Hash index?**
   - A: B-Tree supports range scans; Hash is O(1) equality, no range.
12. **Composite index ordering?**
   - A: Leftmost prefix matters; place most selective/filtered columns first (context-dependent).
13. **Covering index?**
   - A: Index that includes all columns required by a query, avoiding table lookups.
14. **Transactions and isolation levels?**
   - A: READ UNCOMMITTED/COMMITTED, REPEATABLE READ, SERIALIZABLE—trade anomalies vs concurrency.
15. **Dirty/non-repeatable/phantom reads?**
   - A: Dirty: read uncommitted; Non-repeatable: same row changes; Phantom: new rows appear in range.
16. **Locks types?**
   - A: Shared, exclusive, intent, update; granularity at row/page/table.
17. **Deadlock?**
   - A: Cyclic waits for locks; prevent by consistent ordering, timeouts, smaller transactions.
18. **MVCC?**
   - A: Multi-Version Concurrency Control: readers see snapshots; writers don't block readers.
19. **Stored procedures pros/cons?**
   - A: Performance, encapsulation; can hurt portability, versioning, and testing.
20. **Views vs materialized views?**
   - A: View is logical; materialized stores results and needs refresh.
21. **Triggers use cases?**
   - A: Auditing, constraints, cascades—but can hide logic and add latency.
22. **Query optimizer?**
   - A: Chooses efficient plan using statistics and transformations; inspect with EXPLAIN/PLAN.
23. **Partitioning types?**
   - A: Range, hash, list; improves manageability and sometimes performance.
24. **Sharding vs partitioning?**
   - A: Sharding splits across servers; partitioning splits within a server/database.
25. **Replication modes?**
   - A: Synchronous (stronger consistency, higher latency) vs asynchronous (lower latency, possible lag).
26. **CAP theorem?**
   - A: In partition tolerance, you choose between consistency and availability; RDBMS are typically CP or CA within a node.
27. **Consistency models?**
   - A: Strong, eventual, read-your-writes, monotonic reads—affect user-perceived staleness.
28. **Backup strategies?**
   - A: Full, incremental, differential, PITR; test restores regularly.
29. **ER modeling?**
   - A: Identify entities, relationships, cardinalities, attributes, constraints.
30. **Surrogate vs natural keys?**
   - A: Surrogate: synthetic (UUID/serial); Natural: from domain; trade-offs in stability and readability.
31. **Star vs snowflake schema?**
   - A: Star: denormalized dimensions; Snowflake: normalized dimensions; star eases querying.
32. **OLTP vs OLAP?**
   - A: OLTP: many small transactions; OLAP: analytical, long-running aggregates.
33. **Constraints types?**
   - A: NOT NULL, UNIQUE, PRIMARY KEY, FOREIGN KEY, CHECK, DEFAULT.
34. **Cascade delete/update?**
   - A: Propagate changes to child rows; use carefully to avoid surprises.
35. **Temp tables vs CTEs?**
   - A: Temp tables persist intermediate results; CTEs are scoped query expressions; performance varies by engine.
36. **Pessimistic vs optimistic concurrency?**
   - A: Pessimistic uses locks; optimistic detects conflicts (versions/timestamps) on commit.
37. **Hotspotting?**
   - A: Contention for the same rows/pages (e.g., monotonic keys); mitigate with sharding/randomization.
38. **EXPLAIN/ANALYZE usage?**
   - A: Understand join order, index use, row estimates, and actual timings.
39. **Vacuum (Postgres)?**
   - A: Reclaims dead tuples; autovacuum maintains health; tune for workload.
40. **InnoDB vs MyISAM?**
   - A: InnoDB: transactions, row-level locks; MyISAM: table locks, legacy.
41. **WAL/redo logs?**
   - A: Write-ahead logging ensures durability by logging before data pages are written.
42. **Buffer pool/page cache?**
   - A: In-memory cache of pages to reduce disk I/O and improve performance.
43. **Pagination performance tips?**
   - A: Prefer keyset pagination over OFFSET for large pages.
44. **Time-series modeling tips?**
   - A: Partition by time, use append-only patterns, compress, and index on time+entity.
45. **Compliance (PII/GDPR) basics?**
   - A: Minimize collection, encrypt at rest/in transit, access controls, retention policies, audit trails.
46. **Data integrity vs quality?**
   - A: Integrity: correctness enforced by DB; Quality: relevance/accuracy for business use.
47. **Data migration strategies?**
   - A: Big bang vs phased; use dual writes, backfills, and verification checks.
48. **Schema evolution?**
   - A: Backward-compatible migrations, feature flags, expand-and-contract.
49. **NoSQL types?**
   - A: Key-value, document, column-family, graph—choose by access patterns and relationships.
50. **When RDBMS vs NoSQL?**
   - A: RDBMS for strong consistency and relationships; NoSQL for scale, flexible schemas.

### SQL — 50 Q&As
1. **SELECT syntax basics?**
   - A: SELECT columns FROM table WHERE filter GROUP BY ... HAVING ... ORDER BY ... LIMIT ...
2. **WHERE vs HAVING?**
   - A: WHERE filters rows before grouping; HAVING filters groups after aggregation.
3. **JOIN types?**
   - A: INNER, LEFT, RIGHT, FULL; choose based on whether unmatched rows are kept.
4. **CROSS join and self join?**
   - A: CROSS: Cartesian product; Self: join a table to itself to relate rows.
5. **GROUP BY rules?**
   - A: Non-aggregated selected columns must appear in GROUP BY (engine-dependent extensions exist).
6. **DISTINCT vs GROUP BY?**
   - A: DISTINCT removes duplicates; GROUP BY aggregates. DISTINCT ON is engine-specific.
7. **Window functions?**
   - A: Compute analytics over partitions (OVER PARTITION BY/ORDER BY) without collapsing rows.
8. **ROW_NUMBER vs RANK vs DENSE_RANK?**
   - A: ROW_NUMBER unique sequence; RANK has gaps; DENSE_RANK no gaps on ties.
9. **CTE vs subquery?**
   - A: CTE improves readability and recursion; performance similar to subqueries depending on engine.
10. **EXISTS vs IN vs JOIN?**
   - A: EXISTS checks row existence efficiently; IN for small sets; JOIN to fetch columns.
11. **UNION vs UNION ALL?**
   - A: UNION removes duplicates; UNION ALL keeps all rows and is faster.
12. **NULL handling?**
   - A: Use IS NULL/IS NOT NULL; COALESCE/IFNULL to default values; NULLs sort engine-specific.
13. **CASE expression?**
   - A: Conditional logic in queries for derived values.
14. **LIKE and wildcards?**
   - A: % any sequence, _ single character; use ILIKE for case-insensitive (Postgres).
15. **ORDER BY nuances?**
   - A: Collation affects sort; use NULLS FIRST/LAST where supported.
16. **Index usage?**
   - A: Sargable predicates help; functions on columns can prevent index use; composite order matters.
17. **Avoid SELECT *?**
   - A: Select needed columns for performance, stability, and index-only scans.
18. **Upserts?**
   - A: MERGE (ANSI/SQL Server/Oracle), INSERT ... ON CONFLICT (Postgres), ON DUPLICATE KEY (MySQL).
19. **Transactions basics?**
   - A: BEGIN/START TRANSACTION, COMMIT, ROLLBACK to group statements atomically.
20. **Isolation levels in SQL?**
   - A: READ COMMITTED, REPEATABLE READ, SERIALIZABLE; choose per anomaly tolerance.
21. **Deadlocks in SQL?**
   - A: Detect via engine; reduce lock footprints, consistent ordering, retries.
22. **Constraints DDL?**
   - A: CREATE/ALTER TABLE with PRIMARY KEY, FOREIGN KEY, UNIQUE, CHECK, NOT NULL.
23. **Choosing data types?**
   - A: Use smallest sufficient type; match domain semantics; avoid oversized varchars.
24. **Date/time handling?**
   - A: Store in UTC; use TIMESTAMP WITH TIME ZONE if available; careful with DST.
25. **String functions?**
   - A: CONCAT, SUBSTR, LENGTH, TRIM, REPLACE, REGEXP functions vary by engine.
26. **Numeric functions?**
   - A: ROUND, CEIL, FLOOR, ABS, MOD, POWER.
27. **JSON in SQL?**
   - A: Postgres jsonb operators, MySQL JSON_EXTRACT; index json paths where supported.
28. **Pivot/unpivot?**
   - A: Transform rows to columns and vice versa; native in some engines or via CASE aggregates.
29. **Stored procedures vs functions?**
   - A: Procedures perform actions; functions return values and can be used in queries.
30. **Triggers?**
   - A: BEFORE/AFTER INSERT/UPDATE/DELETE for auditing/constraints; beware hidden side effects.
31. **Views?**
   - A: Named queries; good for reuse and security via column-level exposure.
32. **Materialized views?**
   - A: Persisted results; refresh on schedule or on demand.
33. **EXPLAIN usage?**
   - A: Inspect plan, join order, index scans vs seq scans, row estimates.
34. **SQL injection prevention?**
   - A: Use parameterized queries/prepared statements; avoid string concatenation.
35. **Prepared statements?**
   - A: Precompiled execution plan; improves performance and security.
36. **Temporary tables vs table variables?**
   - A: Engine-specific performance/transaction semantics; temp tables often have stats and indexes.
37. **Set operations?**
   - A: UNION, INTERSECT, EXCEPT/MINUS—combine result sets.
38. **Recursive CTEs?**
   - A: Hierarchical queries like org charts and path traversals.
39. **Window frames?**
   - A: ROWS/RANGE BETWEEN ... defines subset for window calculations (e.g., running totals).
40. **LATERAL joins (Postgres)?**
   - A: Join each row to a subquery that can reference that row.
41. **generate_series (Postgres)?**
   - A: Create on-the-fly sequences/dates for joins and testing.
42. **Hierarchical queries?**
   - A: Oracle CONNECT BY or recursive CTEs to traverse trees.
43. **Conditional aggregation pivot?**
   - A: SUM(CASE WHEN ...) to pivot without native PIVOT.
44. **Sargability?**
   - A: Write predicates that allow index use (avoid wrapping indexed columns in functions).
45. **Covering index scans?**
   - A: Queries satisfied entirely from index, avoiding table lookups.
46. **Lock hints (engine-specific)?**
   - A: Control locking behavior (e.g., WITH (NOLOCK) risks dirty reads).
47. **Statistics and ANALYZE?**
   - A: Up-to-date stats improve plans; run ANALYZE or auto-statistics.
48. **Partition pruning?**
   - A: Planner skips irrelevant partitions based on predicates.
49. **Pagination strategies?**
   - A: Use keyset (WHERE id > last_id) for large offsets.
50. **Nth highest salary query?**
   - A: Use DENSE_RANK over salary desc, then filter by rank N.

### Operating Systems (OS) — 50 Q&As
1. **Process vs thread?**
   - A: Process has isolated memory; threads share process memory and resources.
2. **User mode vs kernel mode?**
   - A: Privilege levels; kernel can access hardware; user mode requires system calls.
3. **System call?**
   - A: Controlled entry into kernel to request OS services (e.g., read, write, fork).
4. **Context switch?**
   - A: Saving/restoring CPU state to switch between threads/processes; adds overhead.
5. **Scheduling algorithms?**
   - A: FCFS, SJF/SRTF, Round Robin, Priority, Multi-level feedback queues.
6. **Preemption?**
   - A: OS interrupts a running task to schedule another based on policy.
7. **Deadlock conditions (Coffman)?**
   - A: Mutual exclusion, hold-and-wait, no preemption, circular wait.
8. **Deadlock handling?**
   - A: Prevention, avoidance (Banker), detection and recovery, or ignore.
9. **Mutex vs semaphore vs monitor?**
   - A: Mutex: mutual exclusion lock; Semaphore: counting/ binary; Monitor: lock + condition variables.
10. **Producer–consumer?**
   - A: Coordinate via bounded buffers and condition variables/semaphores.
11. **Paging vs segmentation?**
   - A: Paging divides memory into fixed-size pages; segmentation is variable-size logical units.
12. **Virtual memory?**
   - A: Abstracts large address space with paging; supports isolation and overcommit via disk.
13. **Page replacement algorithms?**
   - A: LRU, FIFO, Optimal (theoretical), CLOCK; aim to minimize page faults.
14. **Thrashing?**
   - A: Excessive paging due to insufficient frames; fix by reducing multiprogramming or tuning.
15. **Demand paging?**
   - A: Load pages on access rather than preloading entire process.
16. **Page table and TLB?**
   - A: Page table maps virtual to physical; TLB caches recent translations.
17. **Filesystems and inodes?**
   - A: Inodes store metadata and block pointers; directories map names to inodes.
18. **Journaling filesystem?**
   - A: Logs metadata (and sometimes data) changes for crash recovery.
19. **Disk scheduling?**
   - A: FCFS, SSTF, SCAN, C-SCAN to optimize head movement.
20. **RAID levels?**
   - A: 0 striping, 1 mirroring, 5 parity, 10 stripe+mirror; trade-offs in performance/fault tolerance.
21. **Boot process?**
   - A: Firmware/UEFI -> bootloader -> kernel -> init/system services.
22. **Interrupts vs polling?**
   - A: Interrupts notify asynchronously; polling periodically checks device state.
23. **DMA?**
   - A: Direct Memory Access: devices transfer data without CPU intervention.
24. **CPU caches and coherence?**
   - A: Multi-level caches; coherence protocols (MESI) keep shared data consistent.
25. **Process states?**
   - A: New, Ready, Running, Waiting/Blocked, Terminated; plus zombie/orphan specifics.
26. **fork vs exec vs clone?**
   - A: fork duplicates process; exec replaces image; clone creates threads (Linux).
27. **Zombie vs orphan?**
   - A: Zombie: terminated, not reaped; Orphan: parent died, adopted by init.
28. **IPC mechanisms?**
   - A: Pipes, FIFOs, message queues, shared memory, sockets, signals.
29. **Signals?**
   - A: Async notifications to processes (e.g., SIGTERM, SIGKILL, SIGINT).
30. **Thread models 1:1 vs M:N?**
   - A: 1:1 maps user threads to kernel threads; M:N multiplexes user threads onto kernel threads.
31. **User vs kernel threads?**
   - A: User threads managed in user space; kernel threads scheduled by OS.
32. **Priority inversion?**
   - A: Lower-priority thread holds lock needed by higher-priority; mitigate with priority inheritance.
33. **Memory protection?**
   - A: Hardware-enforced isolation via page tables and privilege levels.
34. **Address space layout?**
   - A: Text, data, heap, stack, mapped regions; ASLR randomizes to improve security.
35. **ASLR?**
   - A: Address Space Layout Randomization thwarts certain exploits by randomizing addresses.
36. **Unix permissions?**
   - A: rwx for user/group/other; plus ACLs and special bits (suid, sgid, sticky).
37. **Hard vs soft links?**
   - A: Hard link points to inode; soft (symlink) points to path.
38. **Shell vs terminal?**
   - A: Terminal emulates TTY; shell interprets commands (bash, zsh).
39. **Loadable kernel modules?**
   - A: Dynamically extend kernel functionality without reboot.
40. **Device drivers?**
   - A: Kernel components mediating hardware access via uniform interfaces.
41. **Performance metrics?**
   - A: CPU usage, run queue, context switches, I/O wait, memory/swap, latency.
42. **Latency vs throughput?**
   - A: Latency: time per request; Throughput: requests per time; often trade off via batching.
43. **Real-time OS?**
   - A: Guarantees deadlines (hard/soft RT), deterministic scheduling, bounded latencies.
44. **Containers vs VMs?**
   - A: Containers share kernel with isolation (namespaces/cgroups); VMs virtualize hardware.
45. **cgroups and namespaces?**
   - A: Kernel features for resource limits and isolation; basis of containers.
46. **Memory allocators?**
   - A: Buddy, slab, jemalloc/tcmalloc; manage fragmentation and performance.
47. **Copy-on-write?**
   - A: Delay copying pages until modified (e.g., after fork).
48. **NUMA?**
   - A: Non-Uniform Memory Access; memory locality affects performance; pin threads/data.
49. **Swap?**
   - A: Move pages to disk under memory pressure; too much leads to thrashing.
50. **Kernel panic debugging?**
   - A: Use crash dumps, kdump, logs, reproductions; bisect recent changes.

### Networking — 50 Q&As
1. **OSI vs TCP/IP model?**
   - A: OSI has 7 layers; TCP/IP has 4-5 pragmatic layers used on the Internet.
2. **TCP vs UDP?**
   - A: TCP is reliable, ordered, connection-oriented; UDP is connectionless, unordered, best-effort.
3. **TCP three-way handshake?**
   - A: SYN -> SYN-ACK -> ACK establishes sequence numbers and connection state.
4. **TCP teardown?**
   - A: FIN/ACK exchanges or RST; TIME_WAIT prevents delayed packet confusion.
5. **Congestion control?**
   - A: Slow start, congestion avoidance, fast retransmit/recovery; algorithms like CUBIC, Reno.
6. **Flow vs congestion control?**
   - A: Flow: receiver buffer (window); Congestion: network capacity (cwnd) management.
7. **TCP flags?**
   - A: SYN, ACK, FIN, RST, PSH, URG (and ECE/CWR for ECN).
8. **Ports and sockets?**
   - A: Socket = IP + protocol + port; identifies endpoints of communication.
9. **NAT basics?**
   - A: Translates private to public IPs (PAT), conserves IPv4, complicates inbound connections.
10. **DHCP?**
   - A: Assigns IP configuration dynamically (DISCOVER, OFFER, REQUEST, ACK).
11. **DNS resolution?**
   - A: Recursive resolver queries root -> TLD -> authoritative; caches responses.
12. **ARP?**
   - A: Maps IPv4 addresses to MAC addresses on local network; NDP for IPv6.
13. **CIDR and subnetting?**
   - A: IP ranges via prefix length; calculate network/broadcast/host counts.
14. **IPv4 vs IPv6?**
   - A: 32-bit vs 128-bit addresses; IPv6 has simplified header, built-in IPsec, SLAAC.
15. **Routing vs switching?**
   - A: Switching forwards by MAC within LAN; routing forwards by IP across networks.
16. **Static vs dynamic routing?**
   - A: Static manual routes; dynamic protocols (OSPF, BGP) adapt automatically.
17. **OSPF vs BGP?**
   - A: OSPF is link-state IGP within AS; BGP is path-vector EGP between ASes.
18. **VLANs and trunking?**
   - A: Logical LAN segmentation; 802.1Q tagging across trunks between switches.
19. **STP?**
   - A: Spanning Tree Protocol prevents Layer 2 loops by blocking redundant links.
20. **MAC vs IP address?**
   - A: MAC is Layer 2 hardware address; IP is Layer 3 logical address.
21. **HTTP vs HTTPS?**
   - A: HTTPS = HTTP over TLS providing confidentiality, integrity, authenticity.
22. **TLS handshake?**
   - A: Negotiates protocol/ciphers, authenticates server (cert), exchanges keys, then encrypts.
23. **Cipher suites?**
   - A: Define key exchange, auth, encryption, MAC; modern suites use AEAD (e.g., AES-GCM, ChaCha20-Poly1305).
24. **HTTP methods and idempotency?**
   - A: GET/HEAD/PUT/DELETE idempotent; POST/PATCH not necessarily.
25. **REST vs RPC vs GraphQL?**
   - A: REST resource-based; RPC action-based; GraphQL client-driven queries with single endpoint.
26. **WebSockets?**
   - A: Full-duplex persistent connections over a single TCP after HTTP upgrade.
27. **Load balancing L4 vs L7?**
   - A: L4 by IP/port; L7 by HTTP headers/paths/cookies for smarter routing.
28. **Reverse vs forward proxy?**
   - A: Reverse sits in front of servers; forward serves clients outbound traffic.
29. **CDN?**
   - A: Edge caching and delivery network to reduce latency and offload origin.
30. **HTTP caching headers?**
   - A: Cache-Control, Expires, ETag/If-None-Match, Last-Modified/If-Modified-Since.
31. **Cookies vs tokens vs sessions?**
   - A: Cookies store data in browser; tokens (e.g., JWT) prove identity; sessions track server state.
32. **OAuth2 and OIDC?**
   - A: OAuth2 delegates authorization; OIDC adds authentication (ID token) on top of OAuth2.
33. **Firewalls types?**
   - A: Stateless, stateful, next-gen (L7), WAF for HTTP.
34. **IDS/IPS?**
   - A: Detection/prevention systems monitoring traffic for malicious patterns.
35. **Zero trust?**
   - A: Verify explicitly, least privilege, assume breach; identity-centric access.
36. **VPN basics?**
   - A: Encrypted tunnels (IPSec/SSL) for private network access over public internet.
37. **MPLS?**
   - A: Label switching for traffic engineering and VPNs within provider networks.
38. **QoS?**
   - A: Traffic classification, prioritization, shaping, and policing to meet SLAs.
39. **Anycast vs unicast vs multicast vs broadcast?**
   - A: Anycast same IP in many places; unicast one-to-one; multicast one-to-many; broadcast all on LAN.
40. **ICMP tools?**
   - A: ping for reachability; traceroute for path discovery; also TTL/Time Exceeded.
41. **MTU and fragmentation?**
   - A: Max frame size; IP may fragment unless DF set; PMTUD discovers path MTU.
42. **NAT types?**
   - A: SNAT source change, DNAT destination change, PAT many-to-one with ports.
43. **Email protocols?**
   - A: SMTP send; IMAP/POP3 receive; STARTTLS for encryption.
44. **File transfer protocols?**
   - A: FTP (legacy), SFTP (SSH), FTPS (FTP over TLS), SCP (SSH copy).
45. **HTTP/2 and HTTP/3?**
   - A: HTTP/2 multiplexing over TCP; HTTP/3 over QUIC/UDP reduces head-of-line blocking.
46. **DNS record types?**
   - A: A/AAAA, CNAME, MX, TXT, NS, SRV, PTR, SOA.
47. **Private vs public IP ranges?**
   - A: RFC1918: 10/8, 172.16/12, 192.168/16; public routable on internet.
48. **DNS over HTTPS/TLS?**
   - A: DoH/DoT encrypt DNS queries, improving privacy.
49. **Troubleshooting tools?**
   - A: ping, traceroute, nslookup/dig, curl, tcpdump/Wireshark, netstat/ss.
50. **Common web vulns (networking view)?**
   - A: XSS, CSRF, SQLi mitigated via validation, CSP, tokens, least privilege, WAF.

