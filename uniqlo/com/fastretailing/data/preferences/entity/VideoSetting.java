package com.fastretailing.data.preferences.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VideoSetting.kt */
@Metadata
/* loaded from: classes.dex */
public final class VideoSetting {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ VideoSetting[] $VALUES;

    @NotNull
    public static final Companion Companion;

    @NotNull
    private static final VideoSetting DEFAULT;
    public static final VideoSetting PLAY_AUTO = new VideoSetting("PLAY_AUTO", 0, 0);
    public static final VideoSetting PLAY_OFF;
    public static final VideoSetting PLAY_WIFI;

    /* renamed from: id, reason: collision with root package name */
    private final int f8002id;

    /* compiled from: VideoSetting.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final VideoSetting fromId(int i10) {
            VideoSetting videoSetting;
            boolean z10;
            VideoSetting[] values = VideoSetting.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    videoSetting = values[i11];
                    if (videoSetting.getId() == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                } else {
                    videoSetting = null;
                    break;
                }
            }
            if (videoSetting == null) {
                return getDEFAULT();
            }
            return videoSetting;
        }

        @NotNull
        public final VideoSetting getDEFAULT() {
            return VideoSetting.DEFAULT;
        }
    }

    private static final /* synthetic */ VideoSetting[] $values() {
        return new VideoSetting[]{PLAY_AUTO, PLAY_WIFI, PLAY_OFF};
    }

    static {
        VideoSetting videoSetting = new VideoSetting("PLAY_WIFI", 1, 1);
        PLAY_WIFI = videoSetting;
        PLAY_OFF = new VideoSetting("PLAY_OFF", 2, 2);
        VideoSetting[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
        Companion = new Companion(null);
        DEFAULT = videoSetting;
    }

    private VideoSetting(String str, int i10, int i11) {
        this.f8002id = i11;
    }

    @NotNull
    public static a<VideoSetting> getEntries() {
        return $ENTRIES;
    }

    public static VideoSetting valueOf(String str) {
        return (VideoSetting) Enum.valueOf(VideoSetting.class, str);
    }

    public static VideoSetting[] values() {
        return (VideoSetting[]) $VALUES.clone();
    }

    public final int getId() {
        return this.f8002id;
    }
}
