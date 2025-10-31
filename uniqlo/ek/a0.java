package ek;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsEREnum.kt */
/* loaded from: classes2.dex */
public final class a0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a0[] $VALUES;

    @NotNull
    public static final a Companion;
    private final Integer icon;
    public static final a0 STORE = new a0("STORE", 0, Integer.valueOf(R.drawable.ic_store_search));
    public static final a0 NIL = new a0("NIL", 1, null);

    /* compiled from: CmsEREnum.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ a0[] $values() {
        return new a0[]{STORE, NIL};
    }

    static {
        a0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private a0(String str, int i10, Integer num) {
        this.icon = num;
    }

    @NotNull
    public static fs.a<a0> getEntries() {
        return $ENTRIES;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) $VALUES.clone();
    }

    public final Integer getIcon() {
        return this.icon;
    }
}
