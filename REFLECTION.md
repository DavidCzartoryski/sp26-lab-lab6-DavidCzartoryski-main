# Lab 6: AI Coding Agents - Reflection

## Question 1: Survey Confirmation Numbers

### 1a: Pre-Workshop Survey
- [X] I completed the pre-workshop survey
- Pre-survey confirmation number: `456`
- [Survey link](https://forms.gle/hUrsEfTtAaueKHe29) then record the number under the thank-you message
- Note: This number is not unique and your response is anonymous

### 1b: Post-Workshop Survey
- [X] I completed the post-workshop survey
- Post-survey confirmation number: `270`
- [Survey link](https://forms.gle/9MpRjuLQ8fhB53eo6) then record the number under the thank-you message
- Note: This number is not unique and your response is anonymous

**Brief Reflection on Survey:**
- Did your answers change from the pre-workshop survey? [no]
- What changed the most? My confidence in using AI as a learning tool rather than just a shortcut.
- Why do you think your perspective changed (or didn't change)?  I already had experience using AI for coding, but the workshop helped clarify how prompting and intent affect the quality of results.

---

## Question 2: Code Generation Exercise (Part 3)

**What AI Agent/LLM are you using?** (e.g., Claude, Copilot, Cursor, etc.)
[Copilot]

**Purpose:** Generate implementation from tests using different prompting strategies

---

### Approach A: Test-First

**Prompt:**
[Generate Java code that passes the tests in AnimalShelterTests.java.]

**Output:**
[The AI generated Animal, AnimalShelter, and enum classes with logic focused on directly passing the tests.]

**Test Results:**
- Tests passed: Most on the first run, all after small fixes
- What's working: Adding animals, adoption logic, querying by type and size
- What's broken: Initial issues with string comparison, tie-breaking logic, and edge cases

---

### Approach B: Concept-First

**Prompt:**
[I need an AnimalShelter system designed with encapsulation, enums, modular classes, and information hiding. The implementation should support adoption workflows and statistics and pass AnimalShelterTests.java.]

**Output:**
[The AI generated a more structured and readable design with clear separation between Animal and AnimalShelter and consistent use of enums.]

**Test Results:**
- Tests passed:  Nearly all, minor adjustments required
- What's working: Cleaner structure, better readability, safer handling of edge cases
- What's broken: Some test-specific behaviors still needed manual correction

---

### Prompting Approach Comparison

- Which approach did you try first? [test-first]
- Which was faster to get working code? [test-first]
- Which produced code you understood better? Why? Concept-first, because the structure made logical sense beyond just passing tests.
- Did the AI make different design choices? What were they? Yes, test-first was more reactive while concept-first emphasized modularity and encapsulation.
- For concept-first: Did the AI follow your changeability guidance (encapsulation, enums, modularity, information hiding)? What did it follow vs ignore? Mostly yes, but it still optimized heavily for the tests.
- Which approach would you use in the future? Does it depend on the situation?
Concept-first for understanding, test-first for refinement.

**What additional prompts did you require to complete this task? Please list them.**
Why is this test failing?
Why are you using == for string comparison instead of .equals()?
Why does >= fail this test?

**What did you learn about basic prompting?**
More specific prompts lead to better structured and more understandable code.

**How much of the code generated do you understand?**
Most of it, around 85–90% ish

---

## Question 3: Debugging Exercise (Part 4)

**Which codebase did you choose?** [Bank]

**How did you explore the code to understand it?** (diagram, tracing control flow, tracing data flow, etc.)
[I reviewed compiler warnings and inspected class fields and imports to identify unused variables and unused dependencies. I focused on understanding which fields were declared but never referenced and how that affected code quality and maintainability.]

**Bugs you found and fixed:** (brief: what was wrong → how you fixed it)
- Bug 1:AnimalShelter.java imported java.util.HashMap but never used it so I removed the unused import
- Bug 2: BankAccount.java declared the field bankAccount.ownerName but never used it so I updated the class to either use the field or remove it
- Bug 3: Keyboard.java declared the field keyboard.numberOfKeys but never used it so I corrected the implementation so the field was meaningful or removed it

**Did you find all bugs listed in `bugs.md`?** [yes]

**How did you use AI?**
- To understand code: [Yes, I used AI to confirm why unused fields and imports are considered bugs and how they affect maintainability.]
- To get quick fixes: [yes]
- Which was more helpful for learning? Using AI to validate my understanding and confirm best practices, rather than blindly applying fixes.

---

## Question 4: Final Reflection

1. **What surprised you most about working with AI for coding?**
   [How confident AI can sound even when the solution is slightly incorrect.]

2. **What's one thing you'll always do before accepting AI-suggested code?**
   [Read and understand it fully before using it.]

3. **Which prompting strategy worked best for you?** (Test-First vs Concept-First? Diagrams? Explanations vs "fix it"?)
   [Concept-first prompting with tests for validation.]

4. **How will you use AI differently in future assignments?**
   [I will use AI more for explanations and learning rather than just generating code.]

---

### Your AI Usage Philosophy

> "I will use AI to support my learning and speed up iteration, but I will always understand and be able to explain the code I submit."

---

### Commitment

- [X] I will understand code before debugging it
- [X] I will use AI to learn, not to skip learning
- [X] I will not use code I cannot explain
- [X] **I commit to these practices.**
