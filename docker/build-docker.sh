#!/bin/sh
cd arm64 && docker build --platform=linux/arm64 -t arm64-22.04/core .
cd ../
cd amd64 && docker build --platform=linux/amd64 -t amd64-22.04/core .