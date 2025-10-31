package np;

import java.text.MessageFormat;
import java.util.logging.Level;
import mp.c;

/* compiled from: ChannelLoggerImpl.java */
/* loaded from: classes2.dex */
public final class n extends mp.c {

    /* renamed from: a, reason: collision with root package name */
    public final p f25024a;

    /* renamed from: b, reason: collision with root package name */
    public final d3 f25025b;

    /* compiled from: ChannelLoggerImpl.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25026a;

        static {
            int[] iArr = new int[c.a.values().length];
            f25026a = iArr;
            try {
                iArr[c.a.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25026a[c.a.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25026a[c.a.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(p pVar, d3 d3Var) {
        this.f25024a = pVar;
        aj.t.t(d3Var, "time");
        this.f25025b = d3Var;
    }

    public static Level c(c.a aVar) {
        int i10 = a.f25026a[aVar.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return Level.FINEST;
            }
            return Level.FINER;
        }
        return Level.FINE;
    }

    @Override // mp.c
    public final void a(c.a aVar, String str) {
        mp.y yVar = this.f25024a.f25114b;
        Level c10 = c(aVar);
        if (p.f25112c.isLoggable(c10)) {
            p.a(yVar, c10, str);
        }
        if (aVar != c.a.DEBUG) {
            p pVar = this.f25024a;
            synchronized (pVar.f25113a) {
                pVar.getClass();
            }
        }
    }

    @Override // mp.c
    public final void b(c.a aVar, String str, Object... objArr) {
        String str2;
        Level c10 = c(aVar);
        if (aVar != c.a.DEBUG) {
            p pVar = this.f25024a;
            synchronized (pVar.f25113a) {
                pVar.getClass();
            }
        }
        if (p.f25112c.isLoggable(c10)) {
            str2 = MessageFormat.format(str, objArr);
        } else {
            str2 = null;
        }
        a(aVar, str2);
    }
}
