package zh;

import java.nio.charset.Charset;

/* compiled from: StringUtils.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final String f38410a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f38411b;

    static {
        boolean z10;
        String name = Charset.defaultCharset().name();
        f38410a = name;
        if (!"SJIS".equalsIgnoreCase(name) && !"EUC_JP".equalsIgnoreCase(name)) {
            z10 = false;
        } else {
            z10 = true;
        }
        f38411b = z10;
    }
}
