package uj;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppSettingMenu.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @NotNull
    public static final C0458a Companion;
    private static final int ENUM_SIZE;
    private final int label;
    public static final a PUSH_NOTIFICATIONS_AND_PRIVACY_SETTINGS = new a("PUSH_NOTIFICATIONS_AND_PRIVACY_SETTINGS", 0, R.string.text_gdpr_privacy_settings_title);
    public static final a NOTIFICATION_SETTING = new a("NOTIFICATION_SETTING", 1, R.string.text_app_notification_settings);
    public static final a LOCATION_SETTING = new a("LOCATION_SETTING", 2, R.string.text_app_location_settings);
    public static final a VIDEO_SETTING = new a("VIDEO_SETTING", 3, R.string.text_app_setting_video_auto_play);
    public static final a IQ_CHAT_SETTING = new a("IQ_CHAT_SETTING", 4, R.string.text_app_iq_chat_setting);

    private static final /* synthetic */ a[] $values() {
        return new a[]{PUSH_NOTIFICATIONS_AND_PRIVACY_SETTINGS, NOTIFICATION_SETTING, LOCATION_SETTING, VIDEO_SETTING, IQ_CHAT_SETTING};
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [uj.a$a] */
    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Object() { // from class: uj.a.a
        };
        ENUM_SIZE = values().length;
    }

    private a(String str, int i10, int i11) {
        this.label = i11;
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getLabel() {
        return this.label;
    }

    public final boolean isLast() {
        if (ordinal() == ENUM_SIZE - 1) {
            return true;
        }
        return false;
    }
}
