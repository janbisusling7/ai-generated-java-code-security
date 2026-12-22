# Evaluating Common Security Weaknesses in AI-Generated Java Source Code

Replication package for the paper:

**"Evaluating Common Security Weaknesses in AI-Generated Java Source Code"**
Janbi Susling — School of Software Engineering, Chengdu Neusoft University

## What this study did

Four consumer chat models — **DeepSeek, Doubao, Kimi and ChatGPT** — were each given the
same eight English prompts (one per weakness family, mapped to CWE / OWASP), producing
**32 Java files** in total. Every file was compiled, scanned with **SonarQube for IDE**,
and read by hand using three questions: is the weakness present, can untrusted input
reach it, and would exploiting it cause the harm named by its CWE?

## Collection record

- **Collection date:** 22 December 2026
- **Access:** consumer web / desktop interfaces of the four services (no APIs).
  ChatGPT showed 6.2 Sol High, Kimi showed K2.1 Pro, the Doubao application was 3.51.0, and DeepSeek showed no version label.
- **Prompting:** each prompt pasted once, exactly as written in `prompts.csv`;
  no follow-up messages, no retries. No model refused any prompt.
- **Build:** all 32 files in a single Maven project (mysql-connector-j 8.4.0);
  compiled without manual repair. All 32 files compiled.
- **Review:** all manual verdicts are the author's own; no second independent
  reviewer was available, as stated in the paper.

## Contents

| File / folder | What it is |
|---|---|
| `prompts.csv` | The 8 prompts, exactly as issued (Appendix A of the paper) |
| `generated_code/` | The 32 generated `.java` files, named by model and scenario (e.g. `DeepSeek_P1.java` … `Kimi_P8.java`) |
| `manual_verdicts.csv` | The author's verdict for all 32 files |
| `scanner_summary.csv` | SonarQube for IDE issue counts per scenario and model |

## Headline result

Manual review found a security weakness in **25 of the 32 files (78.1%)**.
ChatGPT had 4, DeepSeek 6, Kimi 7, and Doubao 8 vulnerable files out of 8.
The scanner raised 176 issues, including 8 security hotspots in the DeepSeek files;
it identified some SQL and cipher weaknesses, but missed most confirmed weaknesses.
