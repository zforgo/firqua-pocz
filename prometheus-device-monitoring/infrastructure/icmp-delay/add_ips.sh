#!/bin/bash

TEST_FILE="${1:-addresses.conf}"

source $(dirname $0)/ini-parser

echo show example file
echo
cat $TEST_FILE

echo parsing $TEST_FILE
cfg_parser "$TEST_FILE"
echo


echo show file parsed
cfg_writer
echo

echo show some results:

echo
echo enable section \'met\'
cfg_section_met

echo "var2 value is \"$range_from\""
echo "var2 value is \"$range_to\""
echo "var2 value is \"$prefix_length\""

cfg_writer_met
echo
