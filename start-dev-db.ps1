$devDbZipFilename="process-paas-bamoe-postgres-dev.zip"
$devDbInstancePath="process-paas-bamoe-postgres-dev"
$devDbGroupId="com.santander.sgt.apm1952"
$devDbArtifactId="process-paas-bamoe-bpmn-apps-dev-db"
$devDbVersion="3.2.0-SNAPSHOT"

$devDbFullArtifact="$($devDbGroupId):$($devDbArtifactId):$($devDbVersion)"
$devDbJarFilename="$($devDbArtifactId).jar"

# Download jar with embedded DB
if (!(Test-Path -Path $env:USERPROFILE/$devDbJarFilename)) {
	Write-Host -f Green "+ Jar file with embedded PostgreSQL doesn't exists. Downloading from Nexus..."

	# Download Process PaaS BAMOE dev DB artifact if it doesn't exist
	mvn dependency:copy "-Dartifact=$($devDbFullArtifact):jar" "-Dsilent=true" "-Dmdep.overWriteIfNewer=true" "-Dmdep.stripVersion=true" "-DoutputDirectory=$env:USERPROFILE"
} Else {
	Write-Host -f Yellow "+ Jar file with embedded PostgreSQL already exists. Skipping download..."
}

# Create PostgreSQL instance if it doesn't exist yet
If (!(Test-Path -Path $devDbInstancePath) -or (Get-ChildItem -Path $devDbInstancePath -Force | Measure-Object).Count -eq 0){
    Write-host -f Green "+ Dev database doesn't exist. Creating new DB..."
	
	# Extract preconfigured database instance to DB root path
	& jar.exe xvf $env:USERPROFILE\$devDbJarFilename $devDbZipFilename
	Expand-Archive $devDbZipFilename -DestinationPath .

	# Remove zipfile
	Remove-Item $devDbZipFilename
} Else {
    Write-host -f Yellow "+ Dev database already exists. Skipping database creation..."
}

# Start PostgreSQL instance
Write-host -f Green "+ Starting Process PaaS PostgreSQL instance:"
Write-host -f Green "          - Host: localhost"
Write-host -f Green "          - Port: 15432"
Write-host -f Green "          - User: postgres"
Write-host -f Green "          - Password: postgres"
java -jar $env:USERPROFILE\$devDbJarFilename