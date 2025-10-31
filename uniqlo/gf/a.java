package gf;

/* compiled from: MiddleOutFallbackStrategy.java */
/* loaded from: classes2.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final b[] f14765a;

    /* renamed from: b, reason: collision with root package name */
    public final ci.b f14766b = new ci.b();

    public a(b... bVarArr) {
        this.f14765a = bVarArr;
    }

    @Override // gf.b
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (b bVar : this.f14765a) {
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = bVar.k(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return this.f14766b.k(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }
}
