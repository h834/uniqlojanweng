package uj;

import com.fastretailing.data.preferences.entity.VideoSetting;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VideoSettingMenu.kt */
/* loaded from: classes2.dex */
public final class p {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;

    @NotNull
    public static final a Companion;
    private static final int ENUM_SIZE;
    private final int label;
    private boolean selected;

    @NotNull
    private final VideoSetting setting;
    public static final p PLAY_AUTO = new p("PLAY_AUTO", 0, VideoSetting.PLAY_AUTO, R.string.text_video_auto_play_always_play, false, 4, null);
    public static final p PLAY_WIFI = new p("PLAY_WIFI", 1, VideoSetting.PLAY_WIFI, R.string.text_video_auto_play_play_when_connected_to_wifi, false, 4, null);
    public static final p PLAY_OFF = new p("PLAY_OFF", 2, VideoSetting.PLAY_OFF, R.string.text_video_auto_play_do_not_play, false, 4, null);

    private static final /* synthetic */ p[] $values() {
        return new p[]{PLAY_AUTO, PLAY_WIFI, PLAY_OFF};
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [uj.p$a] */
    static {
        p[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Object() { // from class: uj.p.a
        };
        ENUM_SIZE = values().length;
    }

    private p(String str, int i10, VideoSetting videoSetting, int i11, boolean z10) {
        this.setting = videoSetting;
        this.label = i11;
        this.selected = z10;
    }

    @NotNull
    public static fs.a<p> getEntries() {
        return $ENTRIES;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }

    public final int getLabel() {
        return this.label;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final VideoSetting getSetting() {
        return this.setting;
    }

    public final boolean isLast() {
        if (ordinal() == ENUM_SIZE - 1) {
            return true;
        }
        return false;
    }

    public final void setSelected(boolean z10) {
        this.selected = z10;
    }

    public /* synthetic */ p(String str, int i10, VideoSetting videoSetting, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, videoSetting, i11, (i12 & 4) != 0 ? false : z10);
    }
}
