package fk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TextEREnum.kt */
/* loaded from: classes2.dex */
public final class i {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String alignment;
    private final int gravity;
    public static final i LEFT = new i("LEFT", 0, "left", 8388611);
    public static final i CENTER = new i("CENTER", 1, "center", 17);
    public static final i RIGHT = new i("RIGHT", 2, "right", 8388613);

    /* compiled from: TextEREnum.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static i a(String str) {
            i iVar;
            i[] values = i.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    iVar = values[i10];
                    if (Intrinsics.a(iVar.getAlignment(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    iVar = null;
                    break;
                }
            }
            if (iVar == null) {
                return i.LEFT;
            }
            return iVar;
        }
    }

    private static final /* synthetic */ i[] $values() {
        return new i[]{LEFT, CENTER, RIGHT};
    }

    static {
        i[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private i(String str, int i10, String str2, int i11) {
        this.alignment = str2;
        this.gravity = i11;
    }

    @NotNull
    public static fs.a<i> getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    @NotNull
    public final String getAlignment() {
        return this.alignment;
    }

    public final int getGravity() {
        return this.gravity;
    }
}
