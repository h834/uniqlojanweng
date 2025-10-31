package gk;

import com.facebook.stetho.websocket.CloseCodes;
import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;
import v8.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoreType.kt */
/* loaded from: classes2.dex */
public final class b0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b0[] $VALUES;

    @NotNull
    public static final a Companion;
    private final Integer label;
    private final int rawValue;
    public static final b0 NORMAL = new b0("NORMAL", 0, CloseCodes.NORMAL_CLOSURE, null);
    public static final b0 LARGE_STORE = new b0("LARGE_STORE", 1, 1001, Integer.valueOf(R.string.text_largestore));
    public static final b0 FLAGSHIP_STORE = new b0("FLAGSHIP_STORE", 2, 1005, Integer.valueOf(R.string.text_megastore));

    /* compiled from: StoreType.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static b0 a(int i10) {
            b0 b0Var = b0.NORMAL;
            if (i10 != b0Var.getRawValue()) {
                b0 b0Var2 = b0.LARGE_STORE;
                if (i10 != b0Var2.getRawValue()) {
                    b0Var2 = b0.FLAGSHIP_STORE;
                    if (i10 != b0Var2.getRawValue()) {
                        return b0Var;
                    }
                }
                return b0Var2;
            }
            return b0Var;
        }
    }

    /* compiled from: StoreType.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14808a;

        static {
            int[] iArr = new int[b0.values().length];
            try {
                iArr[b0.LARGE_STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b0.FLAGSHIP_STORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14808a = iArr;
        }
    }

    private static final /* synthetic */ b0[] $values() {
        return new b0[]{NORMAL, LARGE_STORE, FLAGSHIP_STORE};
    }

    static {
        b0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private b0(String str, int i10, int i11, Integer num) {
        this.rawValue = i11;
        this.label = num;
    }

    @NotNull
    public static fs.a<b0> getEntries() {
        return $ENTRIES;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) $VALUES.clone();
    }

    public final Integer getLabel() {
        return this.label;
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    @NotNull
    public final a.f toEntityType() {
        int i10 = b.f14808a[ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return a.f.NORMAL;
            }
            return a.f.FLAGSHIP_STORE;
        }
        return a.f.LARGE_STORE;
    }
}
