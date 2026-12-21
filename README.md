# Payments Service Repository – Version Control with Git

## 1. Project Overview

This project demonstrates Git version control concepts through a Java-based Payments Service application.

The project covers repository initialization, Git configuration, meaningful commits, branching, remote repository management, pull requests, code reviews, merge conflict resolution, stash operations and commit recovery.

**Repository:** https://github.com/20sona2005/PaymentsServiceRepository

**Technologies Used:**
- Java
- Git
- GitHub
- IntelliJ IDEA
- Windows PowerShell

## 2. Project Structure

```text
PaymentsServiceRepository
│
├── .gitignore
├── README.md
│
└── src
    └── main
        └── java
            └── org
                └── example
                    ├── Main.java
                    ├── model
                    │   ├── Payment.java
                    │   └── RefundRequest.java
                    ├── service
                    │   ├── RefundValidationService.java
                    │   └── RefundService.java
                    └── exception
                        └── RefundException.java
```

## 3. Task 1 – Repository Initialization and Commits

Initialized the Git repository and configured the user details.

### Commands Used

```bash
git init
git config user.name "20sona2005"
git config user.email "20sona2005@gmail.com"
git config --list
```

Created a `.gitignore` file to exclude unnecessary Java build files, IDE settings and log files.

Created five meaningful commits:

```bash
git add .gitignore src/main/java
git commit -m "Create payment model"

git add src/main/java/org/example/service/RefundValidationService.java
git commit -m "Add refund validation service"

git add src/main/java/org/example/exception/RefundException.java
git commit -m "Add custom refund exception"

git add src/main/java/org/example/model/RefundRequest.java
git commit -m "Add refund request model"

git add src/main/java/org/example/service/RefundService.java
git commit -m "Add refund processing logic"
```

Each commit represents a logical development step.

## 4. Task 2 – Feature Branch and Pull Request

Created a feature branch for the refund validation story.

```bash
git switch -c feature/refund-validation
```

Connected the local repository to GitHub.

```bash
git remote add origin https://github.com/20sona2005/PaymentsServiceRepository.git
git remote -v
```

Pushed the feature branch to GitHub.

```bash
git push -u origin feature/refund-validation
```

Updated the refund validation implementation and pushed the latest changes.

```bash
git add src/main/java/org/example/service/RefundValidationService.java
git commit -m "Improve refund amount validation"
git push
```

### Pull Request Details

**Title:** Add refund validation feature

**Base Branch:** master

**Feature Branch:** feature/refund-validation

The pull request contains the refund validation implementation and a clear description of the changes.

Pull Request: https://github.com/20sona2005/PaymentsServiceRepository/pull/1

## 5. Task 3 – Peer Code Review

Performed a code review using GitHub pull request comments.

Five review comments were recorded covering the following areas:

1. **Naming:** Recommended descriptive parameter names.
2. **Logic:** Suggested checking for duplicate refund requests.
3. **Error Handling:** Recommended meaningful error messages and custom exceptions.
4. **Testing:** Recommended test cases for valid and invalid refund amounts.
5. **Readability:** Suggested adding method documentation.

The review comments were submitted through GitHub.

## 6. Task 4 – Merge Conflict Resolution

Created two parallel development branches and modified the same lines in three Java files.

Merged the branches and encountered merge conflicts.

Resolved the conflicts by reviewing the changes from both branches and selecting the correct implementation.

After resolving the conflicts, added the modified files and committed the changes.

```bash
git add .
git commit -m "Resolve merge conflicts in three files"
```

This activity demonstrated how Git identifies conflicting changes and how developers resolve them before merging.

## 7. Task 5 – Git Stash and Hotfix

Used Git stash to temporarily save unfinished changes while handling an urgent hotfix.

### Commands Used

```bash
git stash
```

Temporarily saves unfinished changes.

```bash
git switch master
```

Switches to the main development branch.

```bash
git add .
git commit -m "Apply urgent payment hotfix"
```

Stages and commits the hotfix.

```bash
git switch feature/refund-validation
git stash pop
```

Returns to the feature branch and restores the unfinished changes.

This activity demonstrated how Git stash helps developers manage urgent changes without losing unfinished work.

## 8. Task 6 – Commit Recovery Using Reflog

Used Git reflog to recover a commit removed by an incorrect reset.

### Commands Used

```bash
git reflog
```

Displays recent changes to the HEAD reference.

```bash
git reset --hard HEAD@{1}
```

Restores the previous commit using the appropriate reflog reference identified during the recovery process.

Verified the recovered commit using:

```bash
git log --oneline
```

This activity demonstrated how Git reflog helps recover commits after accidental reset operations.

## 9. Important Git Commands and Their Uses

| Command | Explanation |
|---|---|
| git init | Initializes a Git repository |
| git config | Configures user details |
| git status | Displays repository status |
| git add | Adds files to staging |
| git commit | Records changes |
| git log --oneline | Displays compact commit history |
| git log --oneline --graph | Displays commit history graphically |
| git branch | Lists branches |
| git switch | Changes branches |
| git switch -c | Creates and switches to a branch |
| git remote add | Connects a remote repository |
| git remote -v | Displays remote URLs |
| git push | Uploads commits |
| git merge | Combines branches |
| git stash | Temporarily saves unfinished changes |
| git stash pop | Restores stashed changes |
| git reflog | Displays recent HEAD movements |
| git reset | Moves the current branch reference |
| git add . | Stages all changes in the current directory |

## 10. Git Commit History

The following command displays the commit history in a compact graphical format.

```bash
git log --oneline --graph --all
```

It helps understand the sequence of commits, branches and merges in the repository.

## 11. Deliverables

The following deliverables are maintained for the project:

1. GitHub repository link.
2. Git commit history with meaningful commits.
3. Feature branch and remote push evidence.
4. Pull request screenshot.
5. Five written code review comments.
6. Merge conflict resolution evidence across three files.
7. Git stash and hotfix demonstration.
8. Git reflog recovery evidence.
9. Git commit graph output.
10. Git command explanation notes.

## 12. Conclusion

The Payments Service Repository demonstrates practical Git version control concepts through a Java application.

The project covers repository management, branching, commits, remote collaboration, pull requests, code reviews, merge conflict resolution, stash operations and commit recovery.

These activities help understand how developers collaborate using Git and maintain a reliable development history.
