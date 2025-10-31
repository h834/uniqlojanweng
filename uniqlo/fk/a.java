package fk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CMSERAnnotationEnum.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @NotNull
    public static final C0187a Companion;

    @NotNull
    private final String alignment;
    private final int gravity;
    public static final a LEFT = new a("LEFT", 0, "left", 8388611);
    public static final a CENTER = new a("CENTER", 1, "center", 17);
    public static final a RIGHT = new a("RIGHT", 2, "right", 8388613);

    /* compiled from: CMSERAnnotationEnum.kt */
    /* renamed from: fk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0187a {
        @NotNull
        public static a a(String str) {
            a aVar;
            a[] values = a.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    aVar = values[i10];
                    if (Intrinsics.a(aVar.getAlignment(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    aVar = null;
                    break;
                }
            }
            if (aVar == null) {
                return a.LEFT;
            }
            return aVar;
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{LEFT, CENTER, RIGHT};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new C0187a();
    }

    private a(String str, int i10, String str2, int i11) {
        this.alignment = str2;
        this.gravity = i11;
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

    @NotNull
    public final String getAlignment() {
        return this.alignment;
    }

    public final int getGravity() {
        return this.gravity;
    }
}
