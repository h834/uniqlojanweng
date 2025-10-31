package com.fastretailing.data.preferences.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: IqChatSetting.kt */
@Metadata
/* loaded from: classes.dex */
public final class IqChatSetting {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ IqChatSetting[] $VALUES;

    @NotNull
    public static final Companion Companion;

    @NotNull
    private static final IqChatSetting DEFAULT;
    public static final IqChatSetting OFF;
    public static final IqChatSetting SHOW_ICON_AND_MESSAGE;
    public static final IqChatSetting SHOW_ICON_ONLY;

    /* renamed from: id, reason: collision with root package name */
    private final int f8001id;

    /* compiled from: IqChatSetting.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IqChatSetting fromId(int i10) {
            IqChatSetting iqChatSetting;
            boolean z10;
            IqChatSetting[] values = IqChatSetting.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    iqChatSetting = values[i11];
                    if (iqChatSetting.getId() == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                } else {
                    iqChatSetting = null;
                    break;
                }
            }
            if (iqChatSetting == null) {
                return getDEFAULT();
            }
            return iqChatSetting;
        }

        @NotNull
        public final IqChatSetting getDEFAULT() {
            return IqChatSetting.DEFAULT;
        }
    }

    private static final /* synthetic */ IqChatSetting[] $values() {
        return new IqChatSetting[]{SHOW_ICON_AND_MESSAGE, SHOW_ICON_ONLY, OFF};
    }

    static {
        IqChatSetting iqChatSetting = new IqChatSetting("SHOW_ICON_AND_MESSAGE", 0, 0);
        SHOW_ICON_AND_MESSAGE = iqChatSetting;
        SHOW_ICON_ONLY = new IqChatSetting("SHOW_ICON_ONLY", 1, 1);
        OFF = new IqChatSetting("OFF", 2, 2);
        IqChatSetting[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
        Companion = new Companion(null);
        DEFAULT = iqChatSetting;
    }

    private IqChatSetting(String str, int i10, int i11) {
        this.f8001id = i11;
    }

    @NotNull
    public static a<IqChatSetting> getEntries() {
        return $ENTRIES;
    }

    public static IqChatSetting valueOf(String str) {
        return (IqChatSetting) Enum.valueOf(IqChatSetting.class, str);
    }

    public static IqChatSetting[] values() {
        return (IqChatSetting[]) $VALUES.clone();
    }

    public final int getId() {
        return this.f8001id;
    }
}
