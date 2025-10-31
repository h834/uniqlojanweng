package ek;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsEREnum.kt */
/* loaded from: classes2.dex */
public final class w {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ w[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final w Large = new w("Large", 0, R.style.Display3);
    public static final w Standard = new w("Standard", 1, R.style.TitleStandard);
    private final int styleRes;

    /* compiled from: CmsEREnum.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        
            if (r1.equals("h4") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        
            if (r1.equals("h3") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
        
            return ek.w.Large;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        
            if (r1.equals("h2") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
        
            if (r1.equals("h1") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
        
            if (r1.equals("h5") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:?, code lost:
        
            return ek.w.Standard;
         */
        /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static w a(String str) {
            if (str != null) {
                switch (str.hashCode()) {
                }
            }
            return w.Large;
        }
    }

    private static final /* synthetic */ w[] $values() {
        return new w[]{Large, Standard};
    }

    static {
        w[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private w(String str, int i10, int i11) {
        this.styleRes = i11;
    }

    @NotNull
    public static fs.a<w> getEntries() {
        return $ENTRIES;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }

    public final int getStyleRes() {
        return this.styleRes;
    }
}
