#!/bin/sh

PATH=$PATH:/usr/sbin

NAME=$1
cryptsetup close $NAME
