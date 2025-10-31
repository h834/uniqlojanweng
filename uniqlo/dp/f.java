package dp;

/* compiled from: BaseWebFragment.kt */
/* loaded from: classes2.dex */
public final class f<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f12215a;

    public f(b bVar) {
        this.f12215a = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.l() == true) goto L8;
     */
    @Override // yq.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        boolean z10;
        String I0;
        wi.a b9;
        String str = (String) obj;
        b bVar = this.f12215a;
        wi.a b10 = lj.o.b(bVar);
        if (b10 != null) {
            z10 = true;
        }
        z10 = false;
        if (!z10 && (b9 = lj.o.b(bVar)) != null) {
            b9.f34280n.d(b9.f34271d);
        }
        fn.a H0 = bVar.H0();
        I0 = bVar.I0();
        fn.a.T(H0, str, I0, false, null, null, 492);
    }
}
