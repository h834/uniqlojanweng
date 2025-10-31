package ll;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f DELIVERY = new f("DELIVERY", 0);
    public static final f MEMBERSHIP = new f("MEMBERSHIP", 1);
    public static final f PURCHASE = new f("PURCHASE", 2);
    public static final f EVENT = new f("EVENT", 3);
    public static final f RECOMMEND = new f("RECOMMEND", 4);

    private static final /* synthetic */ f[] $values() {
        return new f[]{DELIVERY, MEMBERSHIP, PURCHASE, EVENT, RECOMMEND};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private f(String str, int i10) {
    }

    @NotNull
    public static fs.a<f> getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
