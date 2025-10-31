package fk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CMSERAnnotationEnum.kt */
/* loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String type;
    public static final b PRIMARY_DARK = new b("PRIMARY_DARK", 0, "primary-dark", R.color.text_primary_dark);
    public static final b ERROR = new b("ERROR", 1, "error", R.color.text_error);
    public static final b PRIMARY_LIGHT = new b("PRIMARY_LIGHT", 2, "primary-light", R.color.text_primary_light);
    public static final b SECONDARY = new b("SECONDARY", 3, "secondary", R.color.text_secondary);

    /* compiled from: CMSERAnnotationEnum.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static int a(String str) {
            b bVar;
            b[] values = b.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    bVar = values[i10];
                    if (Intrinsics.a(bVar.getType(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    bVar = null;
                    break;
                }
            }
            if (bVar == null) {
                bVar = b.PRIMARY_DARK;
            }
            return bVar.getColorRes();
        }
    }

    private static final /* synthetic */ b[] $values() {
        return new b[]{PRIMARY_DARK, ERROR, PRIMARY_LIGHT, SECONDARY};
    }

    static {
        b[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private b(String str, int i10, String str2, int i11) {
        this.type = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<b> getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
