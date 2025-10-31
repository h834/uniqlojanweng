package yb;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class z3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f37466a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37467b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37468c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f37469d;

    public z3(i3 i3Var, AtomicReference atomicReference, String str, String str2) {
        this.f37466a = atomicReference;
        this.f37467b = str;
        this.f37468c = str2;
        this.f37469d = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m4 l10 = ((d2) this.f37469d.f15764b).l();
        AtomicReference atomicReference = this.f37466a;
        String str = this.f37467b;
        String str2 = this.f37468c;
        l10.i();
        l10.p();
        l10.s(new t4(l10, atomicReference, str, str2, l10.F(false)));
    }
}
