package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String alignment;
    private final int gravity;
    public static final c LEFT = new c("LEFT", 0, "left", 8388611);
    public static final c CENTER = new c("CENTER", 1, "center", 17);
    public static final c RIGHT = new c("RIGHT", 2, "right", 8388613);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static c a(String str) {
            c cVar = c.LEFT;
            if (!Intrinsics.a(str, cVar.getAlignment())) {
                c cVar2 = c.CENTER;
                if (!Intrinsics.a(str, cVar2.getAlignment())) {
                    c cVar3 = c.RIGHT;
                    if (Intrinsics.a(str, cVar3.getAlignment())) {
                        return cVar3;
                    }
                    return cVar2;
                }
                return cVar2;
            }
            return cVar;
        }
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{LEFT, CENTER, RIGHT};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c(String str, int i10, String str2, int i11) {
        this.alignment = str2;
        this.gravity = i11;
    }

    @NotNull
    public static fs.a<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @NotNull
    public final String getAlignment() {
        return this.alignment;
    }

    public final int getGravity() {
        return this.gravity;
    }
}
