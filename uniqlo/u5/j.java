package u5;

import u5.i;

/* compiled from: LottieDrawable.java */
/* loaded from: classes.dex */
public final class j implements i.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32121a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32122b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f32123c;

    public j(i iVar, int i10, int i11) {
        this.f32123c = iVar;
        this.f32121a = i10;
        this.f32122b = i11;
    }

    @Override // u5.i.n
    public final void run() {
        i iVar = this.f32123c;
        c cVar = iVar.f32080b;
        int i10 = this.f32121a;
        int i11 = this.f32122b;
        if (cVar == null) {
            iVar.f32085i.add(new j(iVar, i10, i11));
        } else {
            iVar.f32081c.i(i10, i11 + 0.99f);
        }
    }
}
