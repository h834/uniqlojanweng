package ag;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class w implements fq.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f968a;

    public /* synthetic */ w(int i10) {
        this.f968a = i10;
    }

    @Override // fq.b
    public final void accept(Object obj) {
        switch (this.f968a) {
            case 0:
                mp.t.z("Fetched from cache");
                return;
            default:
                mp.t.E("App foreground rate limited ? : " + ((Boolean) obj));
                return;
        }
    }
}
