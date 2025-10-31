package r;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CharSequence f28917b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f28918c;

    public n(e eVar, int i10, CharSequence charSequence) {
        this.f28918c = eVar;
        this.f28916a = i10;
        this.f28917b = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28918c.y0(this.f28916a, this.f28917b);
    }
}
