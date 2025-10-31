package uj;

import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: IqChatSettingMenu.kt */
/* loaded from: classes2.dex */
public final class d {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;

    @NotNull
    public static final a Companion;
    private static final int ENUM_SIZE;
    private final int label;
    private boolean selected;

    @NotNull
    private final IqChatSetting setting;
    public static final d SHOW_ICON_AND_MESSAGE = new d("SHOW_ICON_AND_MESSAGE", 0, IqChatSetting.SHOW_ICON_AND_MESSAGE, R.string.text_app_iq_chat_show_message, false, 4, null);
    public static final d SHOW_ICON_ONLY = new d("SHOW_ICON_ONLY", 1, IqChatSetting.SHOW_ICON_ONLY, R.string.text_app_iq_chat_hide_message, false, 4, null);
    public static final d OFF = new d("OFF", 2, IqChatSetting.OFF, R.string.text_app_iq_chat_off, false, 4, null);

    private static final /* synthetic */ d[] $values() {
        return new d[]{SHOW_ICON_AND_MESSAGE, SHOW_ICON_ONLY, OFF};
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [uj.d$a] */
    static {
        d[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Object() { // from class: uj.d.a
        };
        ENUM_SIZE = values().length;
    }

    private d(String str, int i10, IqChatSetting iqChatSetting, int i11, boolean z10) {
        this.setting = iqChatSetting;
        this.label = i11;
        this.selected = z10;
    }

    @NotNull
    public static fs.a<d> getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final int getLabel() {
        return this.label;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final IqChatSetting getSetting() {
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

    public /* synthetic */ d(String str, int i10, IqChatSetting iqChatSetting, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, iqChatSetting, i11, (i12 & 4) != 0 ? false : z10);
    }
}
