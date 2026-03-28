#!/bin/bash

TEST_FILE="${1:-addresses.conf}"

SCRIPT_PATH="$(dirname $0)"

source "$SCRIPT_PATH"/ini-file-parser.sh
process_ini_file "$TEST_FILE"
echo "Display Config"
display_config

echo "${sections[@]}"
