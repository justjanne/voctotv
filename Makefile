BACKGROUND_MAIN=\#FFFFFF
BACKGROUND_DEBUG=\#F8921E

.PHONY: all
all: \
	tv/src/main/res/mipmap-mdpi/ic_banner.png \
	tv/src/main/res/mipmap-hdpi/ic_banner.png \
	tv/src/main/res/mipmap-xhdpi/ic_banner.png \
	tv/src/main/res/mipmap-xxhdpi/ic_banner.png \
	tv/src/main/res/mipmap-xxxhdpi/ic_banner.png \
	tv/src/debug/res/mipmap-mdpi/ic_banner.png \
	tv/src/debug/res/mipmap-hdpi/ic_banner.png \
	tv/src/debug/res/mipmap-xhdpi/ic_banner.png \
	tv/src/debug/res/mipmap-xxhdpi/ic_banner.png \
	tv/src/debug/res/mipmap-xxxhdpi/ic_banner.png \
	tv/src/main/ic_banner-playstore.png

tv/src/main/res/mipmap-mdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=160 --export-background=$(BACKGROUND_MAIN) --export-filename=$@ $<

tv/src/main/res/mipmap-hdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=240 --export-background=$(BACKGROUND_MAIN) --export-filename=$@ $<

tv/src/main/res/mipmap-xhdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=320 --export-background=$(BACKGROUND_MAIN) --export-filename=$@ $<

tv/src/main/res/mipmap-xxhdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=480 --export-background=$(BACKGROUND_MAIN) --export-filename=$@ $<

tv/src/main/res/mipmap-xxxhdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=640 --export-background=$(BACKGROUND_MAIN) --export-filename=$@ $<

tv/src/debug/res/mipmap-mdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=160 --export-background=$(BACKGROUND_DEBUG) --export-filename=$@ $<

tv/src/debug/res/mipmap-hdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=240 --export-background=$(BACKGROUND_DEBUG) --export-filename=$@ $<

tv/src/debug/res/mipmap-xhdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=320 --export-background=$(BACKGROUND_DEBUG) --export-filename=$@ $<

tv/src/debug/res/mipmap-xxhdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=480 --export-background=$(BACKGROUND_DEBUG) --export-filename=$@ $<

tv/src/debug/res/mipmap-xxxhdpi/ic_banner.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=640 --export-background=$(BACKGROUND_DEBUG) --export-filename=$@ $<

tv/src/main/ic_banner-playstore.png: design/icon_tv.svg
	inkscape --export-area-page --export-width=1280 --export-background=$(BACKGROUND_MAIN) --export-filename=$@ $<

.PHONY: update-test
update-test:
	curl https://api.media.ccc.de/public/conferences | jq '.' > api/src/test/resources/conferences/index.json
	curl https://api.media.ccc.de/public/conferences/39c3 | jq '.' > api/src/test/resources/conferences/39c3.json
	curl https://api.media.ccc.de/public/events | jq '.' > api/src/test/resources/events/index.json
	curl https://api.media.ccc.de/public/events/341961a3-599d-52b9-8262-34c1757c9698 | jq '.' > api/src/test/resources/events/341961a3-599d-52b9-8262-34c1757c9698.json
	curl https://api.media.ccc.de/public/events/1840 | jq '.' > api/src/test/resources/events/1840.json
	curl https://api.media.ccc.de/public/events/recent | jq '.' > api/src/test/resources/events/recent.json
	curl https://api.media.ccc.de/public/events/popular | jq '.' > api/src/test/resources/events/popular.json
	curl https://api.media.ccc.de/public/events/search?q=gpn | jq '.' > api/src/test/resources/events/search/gpn.json
	curl https://api.media.ccc.de/public/recordings | jq '.' > api/src/test/resources/recordings/index.json
	curl https://api.media.ccc.de/public/recordings/94736 | jq '.' > api/src/test/resources/recordings/94736.json
