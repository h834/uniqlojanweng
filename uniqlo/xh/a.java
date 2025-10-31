package xh;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35726a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f35727b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35728c;

    public /* synthetic */ a(int i10, Object obj, boolean z10) {
        this.f35726a = i10;
        this.f35728c = obj;
        this.f35727b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f35726a;
        boolean z10 = this.f35727b;
        Object obj = this.f35728c;
        switch (i10) {
            case 0:
                ((b) obj).f35729a.e(z10);
                return;
            default:
                ((vi.c) obj).f33454c.e(z10);
                return;
        }
    }
}
