package i2;

import d2.j;
import i2.b;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class z implements j.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.a f16868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t2.k f16869c;

    public /* synthetic */ z(b.a aVar, t2.k kVar, int i10) {
        this.f16867a = i10;
        this.f16868b = aVar;
        this.f16869c = kVar;
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16867a) {
            case 0:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).d(this.f16868b, this.f16869c);
                return;
        }
    }
}
