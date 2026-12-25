# LeetCode Solutions

Accepted LeetCode submissions synced to GitHub with a scheduled GitHub Actions workflow.

## What you'll find here

- One directory per problem, named with its LeetCode number and title
- A problem README and the submitted solution in its original language
- Solutions in Java, JavaScript, and SQL,...
- New accepted submissions synced automatically about every 24 hours


## Browse solutions

Open a problem directory to read the prompt and inspect its solution. Filenames use the `NNNN-problem-title` format, for example [`0001-two-sum`](0001-two-sum/).

## Languages

| Language | File extension |
| --- | --- |
| Java | `.java` |
| JavaScript | `.js` |
| SQL | `.sql` |

This repository is a record of problem-solving practice. For each solution, the problem README provides the challenge context; I am gradually adding concise approach and complexity notes as I revisit solutions.

## Sync troubleshooting

The sync workflow uses the `LEET_CSR` and `LEET_SESSION` repository secrets, which contain LeetCode's `csrftoken` and `LEETCODE_SESSION` cookies. These cookies expire periodically. If the sync fails because LeetCode returns no submission data, log in to LeetCode again and update both repository secrets with the current cookie values in **Settings → Secrets and variables → Actions**, then rerun the workflow. Do not commit cookie values to this repository.
