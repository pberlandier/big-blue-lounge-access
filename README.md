# Good Decisions, Every Time – Supporting Artifacts

This repository contains the implementation artifacts accompanying a series of Medium articles:
- Part 1: [**Good Decisions, Every Time: Why Rules Still Matter in an AI World.**](https://medium.com/ibm-cloud-pak-for-automation/good-decisions-every-time-why-rules-still-matter-in-an-ai-world-ae2b151b3794)
- Part 2: *coming soon*
- Part 3: *coming later*

# Part 1

## Purpose

Support a side-by-side comparison between:

- **Knowledge-based decisioning** (LLM + policy text)
- **Rule-based decisioning** (ODM deterministic rules)

The goal is to illustrate trade-offs in:
- Accuracy and consistency
- Cost and scalability
- Latency
- Governance and auditability

It shows that:
- The rule-based approach guarantees deterministic and auditable decisions.
- The knowledge-based approach demonstrates flexibility but may introduce variability.

## Contents

- **ODM Project Source**  
  IBM Operational Decision Manager (ODM) project implementing the lounge access policy as executable business rules.

- **ODM Decision Service Archive**  
  Exported Decision Center (DC) archive for deploying and executing the decision service.

- **Agent Instructions**
  - **Knowledge-based agent**: Instructions for an agent that reasons over policy text (RAG-style).
  - **Tool-based agent**: Instructions for an agent that delegates decisions to ODM via a decision service.

- **Knowledge Base (Policy Document)**  
  The policy content used by the knowledge-based agent to determine lounge access eligibility.

These artifacts are intended for experimentation, learning, and extension.

## How to Use

1. **Deploy the ODM decision service** from the provided archive.
2. **Configure agents**:
   - Load the policy into the knowledge-based agent.
   - Connect the tool-based agent to the ODM decision service (e.g., via MCP server).
   - Add instructions to the agents


# Part 2

*coming soon*

# Part 3

*coming later*

