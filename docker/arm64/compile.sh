#!/bin/sh
wr="$(cd "$(dirname "$0")" && pwd)"
tmp_dir="/tmp/yuv-converter-cache"
mkdir -p "$tmp_dir"

sudo rsync -arv --delete --exclude-from="$wr/../../.gitignore" \
	"$wr/../.." \
	"$tmp_dir"

docker run \
    --rm -it \
	-v "$tmp_dir":/project \
	arm64-22.04/core \
	sh -c "chmod a+x ./cmake-build.sh && ./cmake-build.sh"

target_lib="$wr/../../src/main/resources/native/linux-arm64/libyuvconverter.so"
cp "$tmp_dir/libyuvconverter.so" "$target_lib"
sudo chmod +xr "$target_lib"