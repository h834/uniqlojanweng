package mp;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: InternalLogId.java */
/* loaded from: classes2.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicLong f23607d = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    public final String f23608a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23609b;

    /* renamed from: c, reason: collision with root package name */
    public final long f23610c;

    public y(String str, String str2, long j10) {
        aj.t.t(str, "typeName");
        aj.t.n("empty type", !str.isEmpty());
        this.f23608a = str;
        this.f23609b = str2;
        this.f23610c = j10;
    }

    public static y a(Class<?> cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new y(simpleName, str, f23607d.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f23608a + "<" + this.f23610c + ">");
        String str = this.f23609b;
        if (str != null) {
            sb2.append(": (");
            sb2.append(str);
            sb2.append(')');
        }
        return sb2.toString();
    }
}
