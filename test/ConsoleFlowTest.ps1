$ErrorActionPreference = 'Stop'
$projectFolder = Split-Path -Parent $PSScriptRoot
$classFolder = Join-Path $projectFolder 'out'
$docsFolder = Join-Path $projectFolder 'docs'
$evidencePath = Join-Path $docsFolder 'blancia-console-test-results.txt'

# Each line is one menu choice or answer, as if typed into the console.
$answers = @(
    '1', '2', '3',
    '8', '3', '104', '4', '2', '5', '5', '1', '3', '21', '0',
    '10', '21', 'Dina Flores', '21', '3',
    '7', '1', '5', '4', '21', '0',
    '6', '1', '5', '4', '2', '0',
    '9', '1', '3', '1', '21', '2', '2', '3', '21', '2', '0',
    '10', '22', 'Test Missing Ticket', '999',
    '10', '22', 'Test Duplicate Ticket', '021',
    '7', '2', '22', '0',
    '9', '1', '2', '0',
    '8', '4', '2', '0',
    '9', '2', '1', '2', '0',
    '8', '5', '0',
    '9', '1', '2', '2', '0',
    '4', 'No Such Zone',
    '4', '',
    '5',
    '4', 'Gate', 'Spill', 'Low', '2026-12-10T09:00',
    '4', 'General Area A', 'Blocked walkway', 'High', '2026-12-10T09:30',
    '5', '5', '5', '0'
)

$output = ($answers -join "`n") | java -cp $classFolder app.Main
if ($LASTEXITCODE -ne 0) {
    throw 'The console app did not finish successfully. Compile Main.java before running this test.'
}

$transcript = $output -join "`n"
$checks = @(
    @{
        Name = 'Venue navigation and crowd-aware route'
        Messages = @('[Gate, Lobby, Cafe, General Area A, Priority Area A, Patio, VIP Area A, General Area B, Priority Area B, VIP Area B]',
            '[Gate, Lobby, General Area A, Patio, Cafe, General Area B, Priority Area B, VIP Area B, VIP Area A, Priority Area A]',
            'Shortest by walkways: [Gate, Lobby, General Area A]',
            'Crowd-aware route: [Gate, Cafe, Patio, General Area A]', 'Crowd-aware score: 3')
    }
    @{
        Name = 'Ticket changes and stack undo'
        Messages = @('Added ticket ID 104.', 'Removed ticket ID 2.',
            'Restored ticket ID 2.', 'Undid addition of ticket ID 104.', '[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20]', 'Added ticket ID 21.')
    }
    @{
        Name = 'Attendee registration, sorting, and searching'
        Messages = @('Registered Dina Flores (21).',
            '1 - Alex Santos', '21 - Dina Flores', 'Found: Dina Flores')
    }
    @{
        Name = 'Event sorting and searching'
        Messages = @('1 - Technology Expo', '2 - Science Convention', '3 - Programming Workshop', '4 - Innovation Summit', 'Found: Science Convention')
    }
    @{
        Name = 'VIP and general admission, with attendee activity'
        Messages = @('Queued John Cruz (GENERAL).', 'Queued Dina Flores (VIP).',
            'Admitted Dina Flores (VIP).', 'Admitted John Cruz (GENERAL).',
            'Activity for Dina Flores:', 'Joined the priority admission line.',
            'Admitted to the venue.', 'Nobody is waiting for admission.')
    }
    @{
        Name = 'Registration checks missing and duplicate ticket IDs'
        Messages = @('Ticket ID 999 was not found in inventory.', 'That ticket ID is already assigned to an attendee.',
            'No matching attendee found.')
    }
    @{
        Name = 'Admission rechecks removed and restored tickets'
        Messages = @('Queued Maria Reyes (PRIORITY).', 'Removed ticket ID 2.',
            'Cannot admit Maria Reyes. Ticket 2 was removed.', 'Cannot queue Maria Reyes. Ticket 2 was not found.',
            'Restored ticket ID 2.', 'Queued Maria Reyes (PRIORITY).', 'Admitted Maria Reyes (PRIORITY).')
    }
    @{
        Name = 'Incident form rejects unknown and blank zones'
        Messages = @('Unknown venue zone.', 'Unknown venue zone.', 'No incidents are waiting.')
    }
    @{
        Name = 'Incident priority and empty queue'
        Messages = @('Handling INC-2 (High) at General Area A', 'Handling INC-1 (Low) at Gate', 'No incidents are waiting.')
    }
)

# Check each message in order so a later step cannot satisfy an earlier check.
$position = 0
$results = foreach ($check in $checks) {
    foreach ($message in $check.Messages) {
        $found = $transcript.IndexOf($message, $position, [StringComparison]::Ordinal)
        if ($found -lt 0) {
            throw "FAIL: $($check.Name). Expected output: $message"
        }
        $position = $found + $message.Length
    }
    "PASS: $($check.Name)"
}

New-Item -ItemType Directory -Path $docsFolder -Force | Out-Null
@(
    'Team 11 console test evidence'
    ''
    $results
    ''
    'Console transcript'
    $output
) | Set-Content -LiteralPath $evidencePath -Encoding utf8

$results
Write-Output "Saved test evidence to $evidencePath"
