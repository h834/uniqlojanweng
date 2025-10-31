package yb;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f37447a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37448b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37449c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37450d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i3 f37451e;

    public y3(i3 i3Var, AtomicReference atomicReference, String str, String str2, boolean z10) {
        this.f37447a = atomicReference;
        this.f37448b = str;
        this.f37449c = str2;
        this.f37450d = z10;
        this.f37451e = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m4 l10 = ((d2) this.f37451e.f15764b).l();
        AtomicReference atomicReference = this.f37447a;
        String str = this.f37448b;
        String str2 = this.f37449c;
        boolean z10 = this.f37450d;
        l10.i();
        l10.p();
        l10.s(new v4(l10, atomicReference, str, str2, l10.F(false), z10));
    }
}
