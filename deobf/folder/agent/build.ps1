# Builds skid-agent.jar (ASM is shaded in so the agent is a single self-contained jar).
$ErrorActionPreference = "Stop"

$root = $PSScriptRoot
$build = Join-Path $root "build"
$classes = Join-Path $build "classes"

# SkidStatic uses the ASM Tree API, so a matching asm + asm-tree pair is required.
$searchRoots = @("$env:USERPROFILE\.gradle\caches", "$env:USERPROFILE\.m2\repository", $root)
$all = Get-ChildItem -Path $searchRoots -Recurse -Filter "asm*-9*.jar" -ErrorAction SilentlyContinue |
       Where-Object { $_.Name -notmatch "sources|javadoc" }

$core = @{}; $tree = @{}
foreach ($f in $all) {
    if ($f.Name -match "^asm-(9[\d.]*)\.jar$")      { $core[$Matches[1]] = $f.FullName }
    if ($f.Name -match "^asm-tree-(9[\d.]*)\.jar$") { $tree[$Matches[1]] = $f.FullName }
}
$version = $core.Keys | Where-Object { $tree.ContainsKey($_) } |
           Sort-Object { [version]($_ -replace '^(\d+\.\d+(\.\d+)?).*$','$1') } -Descending |
           Select-Object -First 1

if (-not $version) { throw "Need a matching asm-9.x.jar and asm-tree-9.x.jar pair. Drop both next to build.ps1." }
$asmJars = @($core[$version], $tree[$version])
$cp = $asmJars -join ";"
Write-Host "[*] using ASM $version"

Remove-Item -Recurse -Force $build -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path $classes | Out-Null

# Compile
$srcs = Get-ChildItem -Path (Join-Path $root "src") -Filter "*.java" | ForEach-Object { $_.FullName }
& javac -cp $cp -d $classes $srcs
if ($LASTEXITCODE -ne 0) { throw "javac failed" }

# Shade ASM into the output so the agent has no external dependencies.
Push-Location $classes
foreach ($j in $asmJars) { & jar xf $j }
Remove-Item -Recurse -Force (Join-Path $classes "META-INF") -ErrorAction SilentlyContinue
Pop-Location

$manifest = Join-Path $build "MANIFEST.MF"
@"
Manifest-Version: 1.0
Premain-Class: SkidAgent
Agent-Class: SkidAgent
Can-Retransform-Classes: true
Can-Redefine-Classes: true
Boot-Class-Path: skid-agent.jar

"@ | Out-File -FilePath $manifest -Encoding ascii

$out = Join-Path $root "skid-agent.jar"
& jar cfm $out $manifest -C $classes .
if ($LASTEXITCODE -ne 0) { throw "jar failed" }

Write-Host "[+] built $out"
Write-Host ""
Write-Host "Run against a sample (in an isolated VM / no network):"
Write-Host "  java -javaagent:$out=out=strings.txt,include=<pkg>,stacks=true -jar <sample.jar>"
