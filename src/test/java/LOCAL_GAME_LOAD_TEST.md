# Local bot system

`LocalGameLoadTest` logs disposable accounts into a local staging server and keeps them online while sending normal walking commands. It is limited to loopback addresses (`127.0.0.1` or `::1`), 1,000 clients, and 25 connection attempts per second; it does not change server connection limits. By default, bots keep running until the process is stopped with `Ctrl+C`.

## Safety prerequisites

- Make a separate copy of the server and its `Data` directory; start the test server from that copy and run the bot command with that copy as the current directory.
- In that copy only, create `Data\LOCAL_LOAD_TEST_STAGING.txt` with the exact single line `STAGING-COPY-ONLY`. The runner requires this marker in addition to the `--staging-copy` acknowledgement.
- Use only unique, disposable usernames and passwords. A matching file under `Data\characters` is not required: the server accepts a missing character as a new account, then writes its character file when it saves the player. Disconnecting accepted bots can create or overwrite files in the staging copy.
- Block outbound network access from the staging server while testing. `PlayerSave.loadGame` contains a legacy external FTP fallback; loopback-only bot connections do not prevent the server from attempting that fallback.
- Do not run this against the shared/production server or real player data. The runner refuses non-loopback targets, but it cannot verify that the server process itself is isolated.

## Prepare accounts

Create a UTF-8 tab-separated file with one disposable account per line. A compact range entry can generate the full 1,000-account list:

```text
@range:loadbot<TAB>001-1000<TAB>disposable-password
```

Use literal tab characters instead of the `<TAB>` placeholders. The range expands to `loadbot001` through `loadbot1000`, all using the specified password; it does not create/register server accounts. No matching `Data\characters\<username>.txt` file is needed; the server treats an unknown username as a new account. Use unique disposable names that do not belong to real players; usernames are case-insensitive, 3-12 ASCII letters/digits/underscores/spaces, and must be unique in the account file. Keep this credential file private and delete it when finished.

## Build and run

From the isolated server copy, run `LoadTest.bat` from the project root. It compiles the runner and the server's `Cryption` implementation, then forwards the options to Java. Example for 100 bots ramped at 5 connections per second, running until stopped:

```powershell
.\LoadTest.bat --host 127.0.0.1 --port 59999 --accounts .\load-test-accounts.tsv --count 100 --connections-per-second 5 --staging-copy
```

Movement defaults to a random destination within 6 tiles of `Configuration.START_LOCATION_X/Y`, sent every 10 seconds. Use `--roam-radius 1-12` and `--move-interval-seconds 2-60` to tune it; `--center-x` and `--center-y` must be supplied together to select another area. `--duration-seconds 1-86400` optionally stops the bots automatically; `0` (the default) means run until `Ctrl+C`.

`--staging-copy` is a required acknowledgement. The runner reports accepted logins, active sessions, walk commands, rejected logins, connection/protocol errors, and early disconnects. Disconnecting bots can create or overwrite character files in the staging copy. Keep the staging server isolated and use only disposable accounts; the runner cannot verify that the server process itself is isolated or guarantee that it can sustain 1,000 live players.