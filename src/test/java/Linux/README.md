# Linux Commands and Shell Scripting – Learning Notes

## Overview

This repository contains my hands-on learning notes on Linux commands, file management, permissions, user and group administration, process monitoring, and shell scripting.

I practiced these commands to understand Linux terminal operations and basic system administration.

## 1. File and Directory Navigation

| Command | Description |
|---|---|
| `ls` | Lists files and directories in the current directory. |
| `ls -l` | Displays files in long format, including permissions, ownership, size, and modification date. |
| `cd <directory>` | Navigates to the specified directory. |
| `cd ..` | Moves to the parent directory. |
| `cd .` | Stays in the current directory. |
| `touch <filename>` | Creates an empty file if it does not exist. |
| `cat input` | Displays the contents of the `input` file. |
| `cat > input` | Creates or overwrites a file with terminal input. Press `Ctrl + D` to save and exit. |

### Examples

```bash
ls
ls -l
cd vinay
cd ..
cd .
touch test
touch ex.sh
cat input
cat > input
```

## 2. File Permissions and Ownership

Linux provides file permissions to control who can read, write, and execute files.

### Permission Values

| Number | Permission | Meaning |
|---|---|---|
| 4 | Read (r) | Allows reading a file. |
| 2 | Write (w) | Allows modifying a file. |
| 1 | Execute (x) | Allows executing a file. |
| 0 | No permission | Denies all access. |

### chmod – Change File Permissions

| Command | Description |
|---|---|
| `chmod 400 test` | Owner: read; group: none; others: none. |
| `chmod 641 friend` | Owner: read/write; group: read; others: execute. |
| `chmod 410 job` | Owner: read; group: execute; others: none. |
| `chmod 460 sample` | Owner: read; group: read/write; others: none. |
| `chmod u=w,g=r,o=x test` | Owner: write; group: read; others: execute. |
| `chmod +x ex.sh` | Adds execute permission to the file for all classes. |

### Understanding chmod 641

- 6 = 4 + 2 = Read + Write.
- 4 = Read.
- 1 = Execute.

Therefore, `chmod 641 friend` gives:
- Owner: `rw-`
- Group: `r--`
- Others: `--x`

### chown – Change Ownership

```bash
chown vinayy:root test
chown vinay:root sample
```

Changes the file's owner and group.

**Note:** Changing ownership generally requires root privileges or appropriate permissions.

## 3. Shell Scripting and Cron Scheduling

Shell scripts automate repetitive tasks using commands written in a file.

### Executing Shell Scripts

```bash
touch ex.sh
vi ex.sh
chmod +x ex.sh
./ex.sh
```

- `touch`: Creates the script file.
- `vi`: Opens the script for editing.
- `chmod +x`: Adds execute permission.
- `./ex.sh`: Executes the script from the current directory.

### Cron – Job Scheduling

Cron is a Linux utility used to schedule commands and scripts automatically.

| Command | Description |
|---|---|
| `apt install cron -y` | Installs cron on Ubuntu/Debian systems. |
| `systemctl start cron` | Starts the cron service. |
| `systemctl restart cron` | Restarts the cron service. |
| `crontab -e` | Opens the current user's cron configuration for editing. |
| `crontab -l` | Lists the current user's scheduled cron jobs. |

### Cron Syntax

```text
* * * * * command
```

The five fields represent:

1. Minute
2. Hour
3. Day of the month
4. Month
5. Day of the week

Example:

```bash
*/5 * * * * echo "Hello Linux" >> /tmp/cron.log
```

This appends a message to the log file every five minutes.

## 4. System Monitoring and Hardware Information

| Command | Description |
|---|---|
| `df -h` | Displays disk space usage in human-readable format. |
| `free -h` | Displays RAM and swap memory usage. |
| `lsblk` | Lists storage devices, partitions, and mount points. |
| `top` | Displays real-time process, CPU, and memory usage. |
| `uname` | Displays the kernel name. |

### Examples

```bash
df -h
free -h
lsblk
top
uname
```

## 5. User and Group Management

Linux supports multiple users and groups to manage system access and permissions.

### User Management

| Command | Description |
|---|---|
| `whoami` | Displays the current username. |
| `users` | Displays users currently logged into the system. |
| `useradd <username>` | Creates a new user account. |
| `passwd <username>` | Sets or changes a user's password. |
| `su <username>` | Switches to another user. |
| `userdel <username>` | Deletes a user account. |

### Examples

```bash
whoami
users
useradd vinay
passwd vinay
su vinay
userdel vinay
```

### Group Management

| Command | Description |
|---|---|
| `groupadd <group>` | Creates a new group. |
| `groups` | Displays groups associated with the current user. |
| `usermod -aG <group> <user>` | Adds a user to a supplementary group. |

### Examples

```bash
groupadd vinay
groups
usermod -aG vinay vinayy
```

**Important:** The `-aG` options append a supplementary group without removing the user's existing supplementary group memberships.

### Linux Account Information Files

| Command | Description |
|---|---|
| `cat /etc/passwd` | Displays user account information. |
| `cat /etc/group` | Displays group definitions and membership information. |

```bash
cat /etc/passwd
cat /etc/group
```

## 6. Text Search, Processes and Utilities

| Command | Description |
|---|---|
| `vi <filename>` | Opens a file in the vi text editor. |
| `grep "Because" test` | Searches for matching lines containing "Because" in the test file. |
| `ps aux` | Displays a detailed list of running processes. |
| `kill <PID>` | Sends a termination signal to a process. |
| `clear` | Clears the terminal screen. |
| `history` | Displays previously executed commands. |

### Examples

```bash
vi test
grep "Because" test
ps aux
kill 4926
clear
history
```

**Note:** `kill 4926` sends the default SIGTERM signal to process ID 4926. It requests graceful termination rather than forcibly killing the process.

## 7. Important Concepts Learned

Through these commands, I practiced the following Linux concepts:

- Navigating directories and managing files.
- Creating, reading, and editing files.
- Understanding Linux file permissions.
- Changing file ownership and group ownership.
- Creating and executing shell scripts.
- Scheduling automated tasks using cron.
- Monitoring CPU, RAM, disk, and running processes.
- Creating and managing Linux users and groups.
- Searching file contents using grep.
- Managing processes using `ps` and `kill`.

## 8. Technologies and Environment

- **Operating System:** Linux
- **Command Line:** Linux Terminal
- **Shell Scripting:** Bash
- **Scheduling:** Cron
- **Text Editor:** vi
- **System Administration:** Users, Groups, Permissions and Processes

