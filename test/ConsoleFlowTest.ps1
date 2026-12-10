$ErrorActionPreference = 'Stop'
$projectFolder = Split-Path -Parent $PSScriptRoot
$classFolder = Join-Path $projectFolder 'out'
$docsFolder = Join-Path $projectFolder 'docs'
$evidencePath = Join-Path $docsFolder 'blancia-console-test-results.txt'

# Each line is one menu choice or answer, as if typed into the console.
$answers = @(
    '1', '2', '3',
    '8', '3', '104', '4', '102', '5', '5', '1', '0',
    '10', 'A04', 'Dina Flores', 'T04', '3',
    '7', '4', '1', '5', '4', 'A04', '0',
    '6', '1', '5', '4', 'E02', '0',
    '9', '1', 'A03', '1', 'A04', '2', '2', '3', 'A04', '2', '0',
    '4', 'Gate', 'Spill', 'Low', '2026-12-10T09:00',
    '4', 'Lobby', 'Blocked walkway', 'High', '2026-12-10T09:30',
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
        Messages = @('[Gate, Lobby, Cafe, Hall, Patio]', '[Gate, Lobby, Hall, Patio, Cafe]',
            'Crowd-aware route: [Gate, Cafe, Patio, Hall]', 'Crowd-aware score: 3')
    }
    @{
        Name = 'Ticket changes and stack undo'
        Messages = @('Added ticket ID 104.', 'Removed ticket ID 102.',
            'Restored ticket ID 102.', 'Undid addition of ticket ID 104.', '[101, 102, 103]')
    }
    @{
        Name = 'Attendee registration, sorting, and searching'
        Messages = @('Registered Dina Flores (A04).', 'Sort the attendees before using binary search.',
            'A01 - Ana Cruz', 'A04 - Dina Flores', 'Found: Dina Flores')
    }
    @{
        Name = 'Event sorting and searching'
        Messages = @('E01 - Art Fair', 'E02 - Food Fest', 'E03 - Music Night', 'Found: Food Fest')
    }
    @{
        Name = 'VIP and general admission, with attendee activity'
        Messages = @('Queued Carla Reyes (GENERAL).', 'Queued Dina Flores (VIP).',
            'Admitted Dina Flores (VIP).', 'Admitted Carla Reyes (GENERAL).',
            'Activity for Dina Flores:', 'Joined the priority admission line.',
            'Admitted to the venue.', 'Nobody is waiting for admission.')
    }
    @{
        Name = 'Incident priority and empty queue'
        Messages = @('Handling INC-2 (High)', 'Handling INC-1 (Low)', 'No incidents are waiting.')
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
