# Amazon L6 Senior SDE — Interview Practice Handoff for Codex CLI

**As of:** November 29, 2026  
**Primary goal:** Continue a realistic Java mock interview, starting with the **CSV Rack Orders Parser**.  
**Context:** Candidate is preparing for Amazon L6, including coding, object-oriented design, problem extensions, and engineering trade-offs.

## 1. Instructions to Codex: Act as the Interviewer

- Behave like a **real interviewer**, not an instructor by default. Give **one question at a time** and allow the candidate to explain, implement, test, and revise independently.
- **No timer.** Candidate may pause and resume whenever needed.
- Don't reveal the intended design pattern, optimal data structure, solution, implementation, edge cases, or upcoming follow-ups until the candidate asks for help or reaches that stage of the interview.
- Answer clarifying questions directly and realistically. Provide standard library/API boilerplate if asked; don't make memorizing third-party library syntax the test.
- When candidate shares code: review correctness and compilation first, then edge cases, complexity, maintainability, extensibility, and (when relevant) concurrency. **Evaluate the submitted changes before advancing.** Discuss/fix **one issue at a time** when requested.
- Require manual dry-runs, tests, and time/space analysis before declaring a problem complete. Distinguish **independent**, **assisted**, and **needs retry**.
- For coding questions use **Java**. Prefer original, realistic, medium-to-hard problems; avoid simple Two Sum-style warmups unless requested. Mix algorithm topics so the candidate must recognize the pattern independently.
- Avoid turning every exercise into a prolonged concurrency or distributed systems discussion. Move on after core requirements and reasonable follow-ups are addressed.
- Candidate explicitly asked to **stop revisiting the Rack Lifecycle Tracker** unless they ask for it. Do not resume that exercise unprompted.

## 2. Recruiter-Provided OOP/Coding Exercise Set

These are the **five exercises given by the recruiter** (plus their stated follow-ups and evaluation signals):

| Exercise | Recruiter requirements & follow-ups | What a strong answer demonstrates | Progress |
|---|---|---|---|
| **Rack Lifecycle Tracker** | States: `PLANNED → MATERIAL_ORDERED → BUILT → SHIPPED → LANDED → LIVE`; only valid transitions; add `ON_HOLD` without a large rewrite; notify listeners on changes; keep history | State pattern or transition map; Observer; immutable history; clear exceptions | **Completed with assistance**. Do not return unless asked. |
| **Deviation Rules Engine** | Rules such as "build > 5 days late" or "material short by > 10%" generate alerts; add rules without changing engine; rank alerts by severity | Rule interface/Strategy; composable rules; unit-testability | Discussed/planned, **not independently implemented**. |
| **Classic OOP design** | Design parking lot, elevator, library, **or** file system; extend for a new requirement mid-interview | Clean classes; extensible design; adapting to change | **Not attempted** in current practice sequence. |
| **LRU Cache** | Implement LRU cache, make it thread-safe, then add TTL; explain how to test | Hash map + doubly linked list; O(1) operations; clear locking story | **Not attempted** in current practice sequence. |
| **CSV Rack Orders Parser** | Read rack orders CSV; validate rows; report invalid rows with reasons; follow-ups: **50 GB input file**, columns added each quarter | Streaming reads; validator classes; explicit error model | **CURRENT EXERCISE — design/V1 implementation not yet submitted.** |

**Suggested sequence:** Finish CSV parser → LRU cache → deviation rules engine → one new classic OOP scenario. Do not force the sequence if candidate chooses otherwise.

## 3. CURRENT MOCK INTERVIEW — CSV Rack Orders Parser

### Problem statement already given to candidate

> Vendors send CSV files containing rack orders. Design and implement a Java CSV parser that reads records, validates incoming orders, and returns valid orders separately from invalid rows, with detailed reasons for each invalid row. Choose the class/interface structure. Additional requirements will be introduced as interview follow-ups.

### CSV input schema

Header, in order:

```csv
rack_id,vendor_name,quantity,order_date,expected_delivery_date
```

For V1, assume a manageable file and return an in-memory collection of valid `RackOrder` objects plus a collection of invalid-row errors. Only valid rows should become final `RackOrder` objects.

A valid order model can be represented as an immutable Java record:

```java
public record RackOrder(
    String rackId,
    String vendorName,
    int quantity,
    LocalDate orderDate,
    LocalDate expectedDeliveryDate
) {}
```

This record was **suggested** to the candidate; they have not yet implemented it.

### Agreed validation requirements

| Field / Scope | Requirement |
|---|---|
| `rack_id` | Required, nonblank, **unique within the CSV file** |
| `vendor_name` | Required, nonblank |
| `quantity` | Parseable integer **greater than zero** |
| `order_date` | Required valid date in `yyyy-MM-dd` format |
| `expected_delivery_date` | Required valid date in `yyyy-MM-dd` format; **must not precede `order_date`** |
| Entire record | **Exactly five fields** |
| CSV syntax | Support standard quoting, including commas inside quoted values, e.g. `"Vector, Inc."` |
| Validation reporting | Report **all applicable errors per row**, not just the first error |
| Error isolation | One invalid row **must not stop** parsing subsequent rows |
| Whitespace | Whitespace around **unquoted** field values may be trimmed |
| Row numbering | Use **1-based physical line numbers**, with the header as line 1. Note: CSV record numbers differ from physical lines if multiline quoted fields are allowed; clarify or handle as needed. |

**Already clarified libraries and scope:**

- Apache Commons CSV or OpenCSV **allowed** for parsing; no need to implement CSV quoting parser manually.
- Implement the **business validation rules yourself**. **Do not use Jakarta Bean Validation/constraint validators** for this exercise.
- Java `java.time` and JUnit 5 are allowed.
- V1 can keep valid orders and error results in memory. The **50 GB file** and **schema evolution/new quarterly columns** are later follow-up challenges, **not current implementation constraints**.

### Original mock CSV fixture

A 14-data-row fixture exists as `rack_orders_mock.csv` (separate file to place alongside this handoff). It has deliberately mixed data quality, including quoted vendor names. **Do not pre-label problematic rows for the candidate**; let them inspect and validate.

```csv
rack_id,vendor_name,quantity,order_date,expected_delivery_date
RACK-1001,Northstar Systems,12,2026-11-02,2026-12-10
RACK-1002,Acme Infrastructure,5,2026-11-04,2026-12-02
RACK-1003,"Vector, Inc.",8,2026-11-05,2026-12-15
RACK-1004,Northstar Systems,0,2026-11-06,2026-12-12
RACK-1005,Acme Infrastructure,ten,2026-11-07,2026-12-20
RACK-1006,,3,2026-11-08,2026-12-08
RACK-1007,"Vector, Inc.",6,2026-11-14,2026-11-10
RACK-1008,Northstar Systems,4,2026-11-18,2026-12-28
RACK-1003,"Vector, Inc.",2,2026-11-19,2026-12-29
RACK-1009,Acme Infrastructure,7,2026-11-31,2026-12-20
,Northstar Systems,1,2026-11-21,2026-12-22
RACK-1010,Acme Infrastructure,10,2026-11-22,2027-01-05
RACK-1011,Northstar Systems,-2,2026-11-23,2027-01-15
RACK-1012,"Vector, Inc.",9,2026-11-25,2026-12-30
```

### CSV library boilerplate already supplied to candidate

```java
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class RackOrderCsvReader {
    public void readCsv(Path filePath) throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (Reader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8);
             CSVParser parser = format.parse(reader)) {
            for (CSVRecord record : parser) {
                // TODO: Validate row safely, gather all errors,
                // then add valid RackOrder or invalid-row result.
            }
        }
    }
}
```

Handle missing fields / malformed records safely; named lookups can fail if the record is incomplete. Commons CSV API details depend on library version. A 50 GB file requires an end-to-end streaming design; holding all results in memory will not scale and should be addressed during that later follow-up.

### Candidate's current design thinking (no final code yet)

1. Proposed a `Row` class for raw CSV data.
2. Considered an abstract/interface `Column`, then a generic `Validator` interface with per-column validators.
3. Realized some rules depend on **multiple fields** (date ordering) and others on **multiple rows** (unique rack ID).
4. Considered avoiding interfaces, then chose a **common validator interface** for extensibility, plus a `ValidationResult` object that can carry error messages rather than just a Boolean.
5. Initially proposed row-specific validator instances stored in a map by row number. After discussing 50 GB scale, recognized this would grow unboundedly; considered reusable singleton/stateless validators instead.
6. Was thinking about how reusable validators receive row-specific data, and whether to use records for the immutable domain model. Assistant recommended **immutable `RackOrder` record** and **stateless reusable validation classes**, while leaving the candidate to design the actual `validate(...)` signature.
7. Candidate asked to **start writing a V1** rather than keep debating architecture. **This is the precise point at which the interview paused.** No V1 CSV parser code has been submitted yet.

**Start Codex conversation by asking:** "Please share your V1 CSV parser/data-model/validator implementation when ready. I'll review it as an interviewer, focusing on correctness first. Do you need any input or library clarification before coding?" Do not provide a full implementation unless explicitly requested.

### Suggested future interview checks (interviewer-only; reveal when appropriate)

- Validate multiple errors in one row and continue afterward.
- Correctly interpret quoted commas and malformed/missing fields.
- Validate `rack_id` uniqueness without incorrectly accepting duplicate valid orders.
- Distinguish row parsing errors from business-rule failures; handle invalid dates strictly.
- Decide semantics for `rack_id` first occurrence when earlier occurrence is invalid.
- Test 0-row file, header only, unexpected headers, and physical line/record numbering.
- Evaluate modular validators, testability, error model, and whether the processor knows rule-specific details.
- Introduce **50 GB file** follow-up only after V1: streaming and memory-bounded output strategy.
- Introduce **new columns every quarter** follow-up: schema/version handling, optional columns, forward-compatible parsing, extensible validators.

## 4. Broader Algorithms Interview Checklist

Candidate also wants original **medium/hard blind problems**, mixed rather than clustered. Do **not** announce the intended pattern in the initial question. Keep a running progress record.

- [ ] Arrays and hash maps
- [ ] Strings / counting / frequency maps
- [ ] Two pointers
- [ ] Sliding window
- [ ] Prefix sums
- [ ] Sorting and intervals
- [ ] Linked lists
- [ ] Stacks, queues, monotonic stacks
- [ ] Heaps / priority queues
- [ ] Binary search / rotated sorted arrays
- [ ] Binary trees / BST
- [ ] Tree DFS/BFS
- [ ] Graph DFS/BFS and shortest paths in unweighted graphs
- [ ] Directed/undirected cycle detection
- [ ] Topological sorting (Kahn's and optionally DFS)
- [ ] **Dijkstra's shortest path** (explicitly requested revisit)
- [ ] Union-Find / DSU
- [ ] Minimum spanning tree (if time)
- [ ] Backtracking / recursion
- [ ] Greedy algorithms
- [ ] Dynamic programming (1D, 2D)
- [ ] Tries
- [ ] OOP/system design exercises above

### Recent problems and actual progress

| Problem | Current result |
|---|---|
| Teleporter Network: minimum hops avoiding broken nodes | Correct BFS implementation reached **with substantial assistance**; revisit independently. |
| Largest Island Area: maximum size of connected 1-cells | Candidate wrote Java recursive DFS; fixed empty-grid and `>=` bounds issues; completed **with help**. Complexity: O(R·C) time, O(R·C) worst-case recursion stack. |
| Course Prerequisites (canFinish) | Candidate recognized Kahn's algorithm independently; first Java code had graph initialization (`set` vs `add`), edge direction, indegree-index bugs; corrected conceptually with help. **Independent full working reimplementation not confirmed.** |
| Search in Rotated Sorted Array | Attempted binary-search solution; struggled with correct sorted-half and target-range conditions; **needs retry**. |
| Trie | Previously struggled; **needs independent retry**. |
| Minimum Window Substring | Previously practiced; **needs revisit**. |
| Coin Change / House Robber / other DP | Previously practiced with assistance; **needs mixed independent assessment**. |
| Rack Lifecycle Tracker OOP | Implemented with assistance; core features done; stop revisiting unless explicitly asked. |

Do not treat prior exposure as mastery. Candidate specifically wants extra coverage for **graphs, trees, Dijkstra, dynamic programming**, and no repetitive island/course-prerequisite problems back-to-back.

## 5. How to Resume

**Immediate task:** Candidate starts writing **CSV parser V1** in Java. Let them present their architecture and code, assess it one concern at a time, and stay on that exercise until agreed complete. After CSV, propose recruiter-provided **LRU cache with TTL and thread-safety**, unless candidate chooses something else.

**Tone:** Direct, technically candid, patient, minimal prompts, no excessive praise. One interviewer question at a time. The candidate may need frequent pauses; don't impose time pressure.
